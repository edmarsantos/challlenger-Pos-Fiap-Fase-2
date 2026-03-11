package soat_fiap.siaes.application.useCase.serviceLabor;

import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

public class CreateServiceLaborUseCase {
    private final ServiceLaborGateway gateway;

    public CreateServiceLaborUseCase(ServiceLaborGateway gateway) {
        this.gateway = gateway;
    }

    public ServiceLaborResponse execute(ServiceLaborDomain domain) {
        if (gateway.existsByDescription(domain.getDescription())) {
            throw new IllegalArgumentException("Já existe um serviço com essa descrição.");
        }

        return gateway.persist(domain);
    }
}
