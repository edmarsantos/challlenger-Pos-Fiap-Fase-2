package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

public class FindByVehicleIdServiceOrderUseCase {
    private final ServiceOrderGateway gateway;

    public FindByVehicleIdServiceOrderUseCase(ServiceOrderGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<ServiceOrderResponse> execute(UUID vehicleId, int page, int size) {
        return this.gateway.findByVehicleId( vehicleId, page, size);
    }
}
