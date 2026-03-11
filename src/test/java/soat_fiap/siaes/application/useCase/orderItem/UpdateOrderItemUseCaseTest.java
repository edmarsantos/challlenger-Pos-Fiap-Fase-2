package soat_fiap.siaes.application.useCase.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.application.useCase.inventory.supply.GetSupplyByIdUseCase;
import soat_fiap.siaes.domain.inventory.enums.ItemType;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.interfaces.orderItem.dto.CreateOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateOrderItemUseCaseTest {

    @Mock
    private OrderItemGateway gateway;
    @Mock
    private GetSupplyByIdUseCase getSupplyByIdInteractor;

    @InjectMocks
    private UpdateOrderItemUseCase useCase;

    @Test
    void shouldUpdateOrderItemSuccessfully() {
        UUID id = UUID.randomUUID();
        UUID newItemId = UUID.randomUUID();
        CreateOrderItemRequest request = new CreateOrderItemRequest(newItemId, 10);

        OrderItemDomain orderItem = mock(OrderItemDomain.class);
        Supply supply = mock(Supply.class);
        when(supply.getId()).thenReturn(newItemId);
        when(supply.getUnitPrice()).thenReturn(BigDecimal.TEN);
        when(supply.getType()).thenReturn(ItemType.PART);

        OrderItemResponse expectedResponse = mock(OrderItemResponse.class);

        when(gateway.findByIdDomain(id)).thenReturn(orderItem);
        when(getSupplyByIdInteractor.execute(newItemId)).thenReturn(supply);
        when(gateway.persist(orderItem)).thenReturn(expectedResponse);

        OrderItemResponse result = useCase.execute(id, request);

        assertNotNull(result);
        verify(orderItem).updateStockItemAndQuantity(newItemId, 10);
        verify(orderItem).updateUnitPrice(BigDecimal.TEN);
        verify(gateway).persist(orderItem);
    }
}
