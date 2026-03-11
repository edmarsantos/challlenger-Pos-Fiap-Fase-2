package soat_fiap.siaes.application.useCase.orderItem;

import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;

import java.util.UUID;

public class DeleteOrderItemUseCase {
    private final OrderItemGateway gateway;

    public DeleteOrderItemUseCase(OrderItemGateway gateway) {
        this.gateway = gateway;
    }

    public void execute(UUID itemId) {
        gateway.deleteById(itemId);
    }
}
