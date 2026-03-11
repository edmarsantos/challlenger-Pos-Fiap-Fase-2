package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;

import java.util.UUID;

public class DeleteServiceOrderUseCase {
    private final ServiceOrderGateway gateway;
    public DeleteServiceOrderUseCase(ServiceOrderGateway gateway) {
        this.gateway = gateway;
    }

    public void execute(UUID serviceOrderId) {
        gateway.deleteById(serviceOrderId);
    }
}
