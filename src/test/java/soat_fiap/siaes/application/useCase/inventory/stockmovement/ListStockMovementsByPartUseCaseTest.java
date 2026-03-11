package soat_fiap.siaes.application.useCase.inventory.stockmovement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListStockMovementsByPartUseCaseTest {

    @Mock
    private StockMovementGateway stockMovementGateway;

    @InjectMocks
    private ListStockMovementsByPartUseCase useCase;

    private PaginationRequest validRequest;
    private UUID partId;

    @BeforeEach
    void setUp() {
        partId = UUID.randomUUID();
        validRequest = new PaginationRequest(0, 10, "createdAt", "DESC");
    }

    @Test
    void execute_shouldReturnPageResponse() {

        StockMovement movement = mock(StockMovement.class);
        PageResponse<StockMovement> expectedResponse = new PageResponse<>(
                List.of(movement), 0, 10, 1L, 1
        );

        when(stockMovementGateway.findByPartId(partId, validRequest)).thenReturn(expectedResponse);

        PageResponse<StockMovement> result = useCase.execute(partId, validRequest);

        assertNotNull(result);
        assertEquals(1, result.content().size());
        verify(stockMovementGateway, times(1)).findByPartId(partId, validRequest);
    }

    @Test
    void execute_shouldThrowExceptionWhenPartIdIsNull() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            useCase.execute(null, validRequest)
        );

        assertEquals("Id da peça não pode ser nulo", exception.getMessage());
        verifyNoInteractions(stockMovementGateway);
    }

    @Test
    void execute_shouldThrowExceptionWhenRequestIsNull() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            useCase.execute(partId, null)
        );

        assertEquals("Paginação não pode ser nulo", exception.getMessage());
        verifyNoInteractions(stockMovementGateway);
    }
}
