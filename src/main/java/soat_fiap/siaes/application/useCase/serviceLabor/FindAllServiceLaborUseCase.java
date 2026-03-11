package soat_fiap.siaes.application.useCase.serviceLabor;

import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

public class FindAllServiceLaborUseCase {
    private final ServiceLaborGateway gateway;

    public FindAllServiceLaborUseCase(ServiceLaborGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<ServiceLaborResponse> execute(int page, int size) {
        return gateway.findAll(page, size);
    }
}
