package soat_fiap.siaes.application.useCase.orderItem;

import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.util.List;
import java.util.UUID;

public class FindAllByOrderUseCase {
    private final OrderItemGateway gateway;

    public FindAllByOrderUseCase(OrderItemGateway gateway) {
        this.gateway = gateway;
    }

    public List<OrderItemResponse> execute(UUID orderActivityId) {
        return gateway.findAllByOrderActivityId(orderActivityId);
    }
}
