package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

public class FindAllMeServiceOrderUseCase {
    private final ServiceOrderGateway gateway;

    public FindAllMeServiceOrderUseCase(ServiceOrderGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<ServiceOrderResponse> execute(int page, int size) {
        return gateway.findAllMe(page, size);
    }
}
