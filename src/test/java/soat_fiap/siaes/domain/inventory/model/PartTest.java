package soat_fiap.siaes.domain.inventory.model;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.inventory.events.part.StockBelowMinimumEvent;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.domain.inventory.enums.ItemType;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.shared.BusinessException;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PartTest {

    private Part createPart(Integer quantity, Integer reserved, Integer minStock) {
        return new Part("Parafuso", BigDecimal.valueOf(0.50), UnitMeasure.UNIT,
                quantity, reserved, "1234567890123", "ABC Indústria", minStock);
    }

    @Test
    void addStock_shouldIncreaseQuantityAndRegisterEvent() {
        Part part = createPart(10, 2, 5);
        part.addStock(5);

        assertThat(part.getQuantity()).isEqualTo(15);
        List<Object> events = part.getDomainEvents();
        assertThat(events).hasSize(1).first().isInstanceOf(StockMovementEvent.class);
    }

    @Test
    void addStock_shouldThrowExceptionWhenAmountIsInvalid() {
        Part part = createPart(10, 2, 5);

        assertThatThrownBy(() -> part.addStock(0))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Quantidade deve ser maior que zero");

        assertThatThrownBy(() -> part.addStock(-5))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Quantidade deve ser maior que zero");
    }

    @Test
    void removeStock_shouldThrowExceptionWhenInsufficient() {
        Part part = createPart(5, 0, 5);

        assertThatThrownBy(() -> part.removeStock(10))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Estoque insuficiente para remover. Disponível: 5, Solicitado: 10");
    }

    @Test
    void checkMinimumStockAlert_shouldTriggerEvent() {
        Part part = createPart(10, 0, 5);

        part.removeStock(6);

        assertThat(part.getQuantity()).isEqualTo(4);
        assertThat(part.isBelowMinimumStock()).isTrue();

        List<Object> events = part.getDomainEvents();
        assertThat(events).anySatisfy(event -> assertThat(event).isInstanceOf(StockBelowMinimumEvent.class));
    }

    @Test
    void handleStockOperation_shouldWorkWithNewEnum() {
        Part part = createPart(10, 2, 5);

        part.handleStockOperation(StockOperation.RESERVE_STOCK, 3);
        assertThat(part.getQuantity()).isEqualTo(7);
        assertThat(part.getReservedQuantity()).isEqualTo(5);

        part.handleStockOperation(StockOperation.CANCEL_RESERVATION, 2);
        assertThat(part.getQuantity()).isEqualTo(9);
        assertThat(part.getReservedQuantity()).isEqualTo(3);

        part.handleStockOperation(StockOperation.CONFIRM_RESERVATION, 1);
        assertThat(part.getReservedQuantity()).isEqualTo(2);
    }

    @Test
    void updatePartData_shouldUpdateFields() {
        Part part = createPart(10, 0, 5);

        part.updatePartData("Novo Nome", BigDecimal.TEN, UnitMeasure.UNIT, 20, 5, 10, "999", "Novo Fab");

        assertEquals("Novo Nome", part.getName());
        assertEquals(20, part.getQuantity());
        assertEquals(5, part.getReservedQuantity());
        assertEquals(10, part.getMinimumStockQuantity());
        assertEquals("999", part.getEan());
    }

    @Test
    void getType_shouldReturnPart() {
        Part part = new Part();
        assertThat(part.getType()).isEqualTo(ItemType.PART);
    }
}
