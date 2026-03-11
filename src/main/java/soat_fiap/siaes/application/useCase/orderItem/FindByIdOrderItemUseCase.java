package soat_fiap.siaes.application.useCase.orderItem;

import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.util.UUID;

public class FindByIdOrderItemUseCase {
    private final OrderItemGateway gateway;

    public FindByIdOrderItemUseCase(OrderItemGateway gateway) {
        this.gateway = gateway;
    }

    public OrderItemResponse execute(UUID id) {
        return gateway.findByIdResponse(id);
    }
}
