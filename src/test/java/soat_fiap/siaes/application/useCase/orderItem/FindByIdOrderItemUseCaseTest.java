package soat_fiap.siaes.application.useCase.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByIdOrderItemUseCaseTest {

    @Mock
    private OrderItemGateway gateway;

    @InjectMocks
    private FindByIdOrderItemUseCase useCase;

    @Test
    void shouldFindOrderItemById() {
        UUID id = UUID.randomUUID();
        OrderItemResponse expectedResponse = mock(OrderItemResponse.class);
        when(gateway.findByIdResponse(id)).thenReturn(expectedResponse);

        OrderItemResponse result = useCase.execute(id);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(gateway).findByIdResponse(id);
    }
}
