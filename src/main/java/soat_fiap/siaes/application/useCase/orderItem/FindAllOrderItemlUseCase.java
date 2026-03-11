package soat_fiap.siaes.application.useCase.orderItem;

import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

public class FindAllOrderItemlUseCase {
    private final OrderItemGateway gateway;

    public FindAllOrderItemlUseCase(OrderItemGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<OrderItemResponse> execute(int page, int size) {
        return gateway.findAll(page, size);
    }
}
