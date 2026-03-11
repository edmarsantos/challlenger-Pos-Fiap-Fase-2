package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

public class FindByUserDocumentServiceOrderUseCase {
    private final ServiceOrderGateway gateway;

    public FindByUserDocumentServiceOrderUseCase(ServiceOrderGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<ServiceOrderResponse> execute(String cpfCnpj, int page, int size) {
        return gateway.findByUserDocumentValue(cpfCnpj, page, size);
    }
}
