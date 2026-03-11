package soat_fiap.siaes.application.useCase.serviceLabor;

import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;

import java.util.UUID;

public class DeleteServiceLaborUseCase {
    private final ServiceLaborGateway gateway;

    public DeleteServiceLaborUseCase(ServiceLaborGateway gateway) {
        this.gateway = gateway;
    }

    public void execute(UUID id) {
        if(gateway.existsById(id)){
            throw new IllegalArgumentException("Serviço informado não existe");
        }
        gateway.deleteById(id);
    }
}
