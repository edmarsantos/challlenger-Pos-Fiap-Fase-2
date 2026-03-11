package soat_fiap.siaes.domain.inventory.model;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.inventory.enums.MovementType;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StockMovementTest {

    @Test
    void calculateTotalPrice_should_return_quantity_multiplied_by_unit_price() {
        UUID partId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();

        StockMovement movement = new StockMovement(
                partId,
                MovementType.SAIDA_OS,
                8,
                20,
                12,
                BigDecimal.valueOf(10),
                orderId
        );

        BigDecimal result = movement.calculateTotalPrice();
        assertEquals(BigDecimal.valueOf(80), result);
    }

    @Test
    void constructor_should_initialize_total_value_correctly() {
        StockMovement movement = new StockMovement(
                UUID.randomUUID(),
                MovementType.ENTRADA,
                5,
                10,
                15,
                BigDecimal.valueOf(7),
                null
        );

        assertEquals(BigDecimal.valueOf(35), movement.getTotalValue());
    }

}
