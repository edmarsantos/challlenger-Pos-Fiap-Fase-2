package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;





public class FindByVehiclePlaceServiceOrderUseCase {
    private final ServiceOrderGateway gateway;

    public FindByVehiclePlaceServiceOrderUseCase(ServiceOrderGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<ServiceOrderResponse> execute(String plate, int page, int size) {
        return this.gateway.findByVehiclePlateIgnoreCase( plate, page, size);
    }
}
