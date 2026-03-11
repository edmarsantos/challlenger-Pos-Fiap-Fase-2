package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.util.UUID;

public class FindByIdServiceOrderUseCase {
    private final ServiceOrderGateway gateway;

    public FindByIdServiceOrderUseCase(ServiceOrderGateway gateway) {
        this.gateway = gateway;
    }

    public ServiceOrderResponse execute(UUID id) {
        return this.gateway.findByIdResponse(id);
    }
}
