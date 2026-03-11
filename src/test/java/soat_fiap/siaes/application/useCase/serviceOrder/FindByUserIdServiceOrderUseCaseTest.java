package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByUserIdServiceOrderUseCaseTest {

    @Mock
    private ServiceOrderGateway gateway;

    @InjectMocks
    private FindByUserIdServiceOrderUseCase useCase;

    @Test
    void shouldFindServiceOrdersByUserId() {
        UUID userId = UUID.randomUUID();
        int page = 0;
        int size = 10;
        PageResponse<ServiceOrderResponse> expectedResponse = mock(PageResponse.class);

        when(gateway.findByUserId(userId, page, size)).thenReturn(expectedResponse);

        PageResponse<ServiceOrderResponse> result = useCase.execute(userId, page, size);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(gateway).findByUserId(userId, page, size);
    }
}
