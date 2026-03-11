package soat_fiap.siaes.application.useCase.inventory.stockmovement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.StockMovement;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterStockMovementUseCaseTest {

    @Mock
    private StockMovementGateway stockMovementGateway;

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private RegisterStockMovementUseCase useCase;

    @Test
    void execute_shouldRegisterSuccessfully() {

        UUID partId = UUID.randomUUID();
        StockMovementEvent event = new StockMovementEvent(partId, MovementType.ENTRADA, 10, 100, 110);

        Part part = mock(Part.class);
        when(part.getUnitPrice()).thenReturn(new BigDecimal("50.00"));
        when(partGateway.findById(partId)).thenReturn(Optional.of(part));
        when(stockMovementGateway.save(any(StockMovement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        StockMovement result = useCase.execute(event);

        assertNotNull(result);
        assertEquals(partId, result.getPartId());
        assertEquals(10, result.getQuantity());
        assertEquals(new BigDecimal("50.00"), result.getUnitPrice());
        verify(stockMovementGateway, times(1)).save(any(StockMovement.class));
    }

    @Test
    void execute_shouldUseZeroPriceWhenPartPriceIsNull() {

        UUID partId = UUID.randomUUID();
        StockMovementEvent event = new StockMovementEvent(partId, MovementType.SAIDA, 5, 50, 45);

        Part part = mock(Part.class);
        when(part.getUnitPrice()).thenReturn(null);
        when(partGateway.findById(partId)).thenReturn(Optional.of(part));
        when(stockMovementGateway.save(any(StockMovement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        StockMovement result = useCase.execute(event);
        assertEquals(BigDecimal.ZERO, result.getUnitPrice());
    }

    @Test
    void execute_shouldThrowExceptionWhenPartNotFound() {

        UUID partId = UUID.randomUUID();
        StockMovementEvent event = new StockMovementEvent(partId, MovementType.ENTRADA, 10, 0, 10);

        when(partGateway.findById(partId)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(event)
        );

        assertTrue(exception.getMessage().contains("Peça não encontrada"));
        verify(stockMovementGateway, never()).save(any());
    }

}
