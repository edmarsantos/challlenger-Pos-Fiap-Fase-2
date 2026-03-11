package soat_fiap.siaes.application.useCase.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.application.useCase.inventory.item.GetItemByIdUseCase;
import soat_fiap.siaes.application.useCase.orderActivity.FindByIdOrderActivityUseCase;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateOrderItemUseCaseTest {

    @Mock
    private OrderItemGateway gateway;
    @Mock
    private GetItemByIdUseCase getItemByIdUseCase;
    @Mock
    private FindByIdOrderActivityUseCase findByIdOrderActivityUseCase;

    @InjectMocks
    private CreateOrderItemUseCase useCase;

    @Test
    void shouldCreateOrderItemSuccessfully() {
        UUID itemId = UUID.randomUUID();
        UUID orderActivityId = UUID.randomUUID();
        AddOrderItemRequest request = new AddOrderItemRequest(orderActivityId, itemId, 5);

        Item item = mock(Item.class);
        when(item.getId()).thenReturn(itemId);
        when(item.getUnitPrice()).thenReturn(BigDecimal.TEN);

        OrderActivityDomain activity = mock(OrderActivityDomain.class);
        when(activity.getId()).thenReturn(orderActivityId);

        OrderItemDomain savedItem = mock(OrderItemDomain.class);
        OrderItemResponse expectedResponse = mock(OrderItemResponse.class);

        when(getItemByIdUseCase.execute(itemId)).thenReturn(item);
        when(findByIdOrderActivityUseCase.findByIdDomain(orderActivityId)).thenReturn(activity);
        when(gateway.persist(any(OrderItemDomain.class))).thenReturn(expectedResponse);

        OrderItemResponse result = useCase.execute(request);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(gateway).persist(any(OrderItemDomain.class));
    }

    @Test
    void shouldThrowExceptionWhenQuantityIsInvalid() {
        AddOrderItemRequest request = new AddOrderItemRequest(UUID.randomUUID(), UUID.randomUUID(), 0);
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(request));
    }

    @Test
    void shouldThrowExceptionWhenItemIsNull() {
        AddOrderItemRequest request = new AddOrderItemRequest(UUID.randomUUID(), null, 5);
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(request));
    }

    @Test
    void shouldThrowExceptionWhenActivityIsNull() {
        AddOrderItemRequest request = new AddOrderItemRequest(null, UUID.randomUUID(), 5);
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(request));
    }
}
