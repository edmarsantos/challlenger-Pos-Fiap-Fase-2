package soat_fiap.siaes.application.useCase.orderActivity;

import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.List;
import java.util.UUID;

public class FindByServiceOrderIdUseCase {
    private final OrderActivityGateway gateway;

    public FindByServiceOrderIdUseCase(OrderActivityGateway gateway) {
        this.gateway = gateway;
    }

    public List<OrderActivityResponse> execute(UUID orderId) {
        return gateway.findByServiceOrder(orderId);
    }
}
