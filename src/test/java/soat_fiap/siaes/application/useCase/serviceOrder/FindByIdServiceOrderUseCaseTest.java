package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByIdServiceOrderUseCaseTest {

    @Mock
    private ServiceOrderGateway gateway;

    @InjectMocks
    private FindByIdServiceOrderUseCase useCase;

    @Test
    void shouldFindServiceOrderById() {
        UUID id = UUID.randomUUID();
        ServiceOrderResponse expectedResponse = mock(ServiceOrderResponse.class);

        when(gateway.findByIdResponse(id)).thenReturn(expectedResponse);

        ServiceOrderResponse result = useCase.execute(id);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(gateway).findByIdResponse(id);
    }
}
