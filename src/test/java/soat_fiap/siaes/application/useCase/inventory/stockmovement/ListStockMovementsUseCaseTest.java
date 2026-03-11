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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListStockMovementsUseCaseTest {

    @Mock
    private StockMovementGateway stockMovementGateway;

    @InjectMocks
    private ListStockMovementsUseCase useCase;

    private PaginationRequest validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new PaginationRequest(0, 10, "createdAt", "DESC");
    }

    @Test
    void execute_shouldReturnPageResponse() {

        StockMovement movement = mock(StockMovement.class);
        PageResponse<StockMovement> expectedResponse = new PageResponse<>(
                List.of(movement), 0, 10, 1L, 1
        );

        when(stockMovementGateway.findAll(validRequest)).thenReturn(expectedResponse);

        PageResponse<StockMovement> result = useCase.execute(validRequest);

        assertNotNull(result);
        assertEquals(1, result.content().size());
        verify(stockMovementGateway, times(1)).findAll(validRequest);
    }

    @Test
    void execute_shouldThrowExceptionWhenRequestIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(null)
        );

        assertEquals("Paginação não pode ser nulo", exception.getMessage());
        verifyNoInteractions(stockMovementGateway);
    }

}
