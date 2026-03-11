package soat_fiap.siaes.application.useCase.inventory.item;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.item.ItemGateway;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.BusinessException;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProcessItemStockOperationUseCaseTest {

    @Mock
    private ItemGateway itemGateway;

    @InjectMocks
    private ProcessItemStockOperationUseCase processItemStockOperationUseCase;

    @Test
    void execute_shouldThrowExceptionWhenQuantityIsInvalid() {
        UUID id = UUID.randomUUID();

        assertThatThrownBy(() -> processItemStockOperationUseCase.execute(id, StockOperation.RESERVE_STOCK, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Quantidade deve ser maior que zero");

        assertThatThrownBy(() -> processItemStockOperationUseCase.execute(id, StockOperation.RESERVE_STOCK, -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Quantidade deve ser maior que zero");

        verifyNoInteractions(itemGateway);
    }

    @Test
    void execute_shouldThrowNotFoundExceptionWhenItemDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(itemGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> processItemStockOperationUseCase.execute(id, StockOperation.RESERVE_STOCK, 10))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Item não encontrado: " + id);

        verify(itemGateway, never()).save(any());
    }

    @Test
    void execute_shouldProcessReserveStockForPart() {
        UUID id = UUID.randomUUID();
        Part part = new Part(id);
        part.updatePartData("Filtro de Óleo", BigDecimal.valueOf(50), UnitMeasure.UNIT, 10, 0, 2, "EAN123", "Bosch");

        when(itemGateway.findById(id)).thenReturn(Optional.of(part));
        when(itemGateway.save(any(Item.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Item result = processItemStockOperationUseCase.execute(id, StockOperation.RESERVE_STOCK, 3);

        assertThat(result).isInstanceOf(Part.class);
        Part resultPart = (Part) result;
        assertThat(resultPart.getQuantity()).isEqualTo(7); // 10 - 3
        assertThat(resultPart.getReservedQuantity()).isEqualTo(3); // 0 + 3

        verify(itemGateway).save(part);
    }

    @Test
    void execute_shouldProcessConfirmReservationForPart() {

        UUID id = UUID.randomUUID();
        Part part = new Part(id);
        part.updatePartData("Pastilha", BigDecimal.valueOf(100), UnitMeasure.UNIT, 10, 5, 2, "EAN456", "Fras-le");

        when(itemGateway.findById(id)).thenReturn(Optional.of(part));
        when(itemGateway.save(any(Item.class))).thenAnswer(i -> i.getArgument(0));

        Item result = processItemStockOperationUseCase.execute(id, StockOperation.CONFIRM_RESERVATION, 2);

        Part resultPart = (Part) result;
        assertThat(resultPart.getReservedQuantity()).isEqualTo(3);
        assertThat(resultPart.getQuantity()).isEqualTo(10);

        verify(itemGateway).save(part);
    }

    @Test
    void execute_shouldThrowExceptionWhenSupplyIsUnavailable() {
        UUID id = UUID.randomUUID();
        Supply supply = new Supply("Graxa", BigDecimal.TEN, UnitMeasure.UNIT, "Fornecedor X", false);

        when(itemGateway.findById(id)).thenReturn(Optional.of(supply));

        assertThatThrownBy(() -> processItemStockOperationUseCase.execute(id, StockOperation.RESERVE_STOCK, 1))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Não há insumo disponível em estoque");

        verify(itemGateway, never()).save(any());
    }

    @Test
    void execute_shouldAllowOperationWhenSupplyIsAvailable() {
        UUID id = UUID.randomUUID();
        Supply supply = new Supply("Estopa", BigDecimal.valueOf(5), UnitMeasure.UNIT, "Fornecedor Y", true);

        when(itemGateway.findById(id)).thenReturn(Optional.of(supply));
        when(itemGateway.save(any(Item.class))).thenAnswer(i -> i.getArgument(0));

        Item result = processItemStockOperationUseCase.execute(id, StockOperation.RESERVE_STOCK, 10);

        assertThat(result).isNotNull()
        .isInstanceOf(Supply.class);
        verify(itemGateway).save(supply);
    }
}
