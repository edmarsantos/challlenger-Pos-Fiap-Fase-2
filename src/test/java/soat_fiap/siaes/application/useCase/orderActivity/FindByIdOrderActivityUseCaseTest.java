package soat_fiap.siaes.application.useCase.orderActivity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByIdOrderActivityUseCaseTest {

    @Mock
    private OrderActivityGateway gateway;

    @InjectMocks
    private FindByIdOrderActivityUseCase useCase;

    @Test
    void shouldFindOrderActivityById() {
        UUID id = UUID.randomUUID();
        OrderActivityResponse expectedResponse = mock(OrderActivityResponse.class);
        when(gateway.findByIdResponse(id)).thenReturn(expectedResponse);

        OrderActivityResponse result = useCase.execute(id);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(gateway).findByIdResponse(id);
    }
}
