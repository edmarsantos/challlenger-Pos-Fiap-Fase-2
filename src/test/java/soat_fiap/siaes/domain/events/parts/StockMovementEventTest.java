package soat_fiap.siaes.domain.events.parts;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.domain.inventory.model.Part;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StockMovementEventTest {

    @Test
    void shouldCalculateBalanceAfterForOutOs() {
        UUID partId = UUID.randomUUID();

        Part part = mock(Part.class);
        when(part.getId()).thenReturn(partId);
        when(part.getQuantity()).thenReturn(10);

        StockMovementEvent event =
                new StockMovementEvent(part, MovementType.SAIDA_OS, 3);

        assertEquals(partId, event.id());
        assertEquals(MovementType.SAIDA_OS, event.movementType());
        assertEquals(3, event.quantity());
        assertEquals(10, event.balanceBefore());
        assertEquals(7, event.balanceAfter());
    }

    @Test
    void shouldCalculateBalanceAfterForIn() {
        UUID partId = UUID.randomUUID();

        Part part = mock(Part.class);
        when(part.getId()).thenReturn(partId);
        when(part.getQuantity()).thenReturn(10);

        StockMovementEvent event =
                new StockMovementEvent(part, MovementType.ENTRADA, 5);

        assertEquals(partId, event.id());
        assertEquals(MovementType.ENTRADA, event.movementType());
        assertEquals(5, event.quantity());
        assertEquals(10, event.balanceBefore());
        assertEquals(15, event.balanceAfter());
    }

}
