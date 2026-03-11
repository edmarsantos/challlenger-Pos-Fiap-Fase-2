package soat_fiap.siaes.application.useCase.serviceLabor;

import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

import java.util.UUID;

public class FindByIdServiceLaborUseCase {
    private final ServiceLaborGateway gateway;

    public FindByIdServiceLaborUseCase(ServiceLaborGateway gateway) {
        this.gateway = gateway;
    }

    public ServiceLaborResponse execute(UUID id) {
        return this.gateway.findByIdResponse(id);
    }
}
