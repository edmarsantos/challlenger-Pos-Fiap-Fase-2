package soat_fiap.siaes.application.useCase.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindAllByOrderUseCaseTest {

    @Mock
    private OrderItemGateway gateway;

    @InjectMocks
    private FindAllByOrderUseCase useCase;

    @Test
    void shouldFindAllByOrder() {
        UUID orderId = UUID.randomUUID();
        List<OrderItemResponse> expectedList = Collections.singletonList(mock(OrderItemResponse.class));
        when(gateway.findAllByOrderActivityId(orderId)).thenReturn(expectedList);

        List<OrderItemResponse> result = useCase.execute(orderId);

        assertNotNull(result);
        assertEquals(expectedList, result);
        verify(gateway).findAllByOrderActivityId(orderId);
    }
}
