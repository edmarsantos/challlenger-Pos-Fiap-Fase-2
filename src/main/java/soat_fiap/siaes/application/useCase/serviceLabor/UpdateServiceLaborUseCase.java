package soat_fiap.siaes.application.useCase.serviceLabor;

import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

public class UpdateServiceLaborUseCase {
    private final ServiceLaborGateway gateway;

    public UpdateServiceLaborUseCase(ServiceLaborGateway gateway) {
        this.gateway = gateway;
    }

    public ServiceLaborResponse execute(ServiceLaborDomain domain) {
        if(gateway.existsById(domain.getId())){
            throw new IllegalArgumentException("Serviço informado não existe");
        }

        if (gateway.existsByDescriptionAndIdNot(domain.getDescription(), domain.getId())) {
            throw new IllegalArgumentException("Já existe um serviço com essa descrição.");
        }
        return gateway.persist(domain);
    }
}
