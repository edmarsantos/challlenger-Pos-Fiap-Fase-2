package soat_fiap.siaes.application.useCase.orderActivity;

import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.UUID;

public class FindByIdOrderActivityUseCase {
    private final OrderActivityGateway gateway;

    public FindByIdOrderActivityUseCase(OrderActivityGateway gateway) {
        this.gateway = gateway;
    }

    public OrderActivityResponse execute(UUID id) {
        return gateway.findByIdResponse(id);
    }

    public OrderActivityDomain findByIdDomain(UUID id) {
        return gateway.findByIdDomain(id);
    }
}
