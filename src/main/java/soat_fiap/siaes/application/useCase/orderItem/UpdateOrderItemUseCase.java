package soat_fiap.siaes.application.useCase.orderItem;

import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.application.useCase.inventory.supply.GetSupplyByIdUseCase;
import soat_fiap.siaes.domain.inventory.enums.ItemType;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.interfaces.orderItem.dto.CreateOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.util.UUID;

public class UpdateOrderItemUseCase {
    private final OrderItemGateway gateway;
    private final GetSupplyByIdUseCase getSupplyByIdInteractor;

    public UpdateOrderItemUseCase(OrderItemGateway gateway, GetSupplyByIdUseCase getSupplyByIdInteractor) {
        this.gateway = gateway;
        this.getSupplyByIdInteractor = getSupplyByIdInteractor;
    }

    public OrderItemResponse execute(UUID id, CreateOrderItemRequest request) {
        OrderItemDomain orderItem = this.gateway.findByIdDomain(id);

        Supply supply = this.getSupplyByIdInteractor.execute(request.itemId());

        orderItem.updateStockItemAndQuantity(supply.getId(), request.quantity());

        if (ItemType.PART.equals(supply.getType())) {
            orderItem.updateUnitPrice(supply.getUnitPrice());
        }

        return gateway.persist(orderItem);
    }
}
