package soat_fiap.siaes.application.useCase.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindAllOrderItemlUseCaseTest {

    @Mock
    private OrderItemGateway gateway;

    @InjectMocks
    private FindAllOrderItemlUseCase useCase;

    @Test
    void shouldFindAllOrderItems() {
        int page = 0;
        int size = 10;
        PageResponse<OrderItemResponse> expectedResponse = mock(PageResponse.class);

        when(gateway.findAll(page, size)).thenReturn(expectedResponse);

        PageResponse<OrderItemResponse> result = useCase.execute(page, size);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(gateway).findAll(page, size);
    }
}
