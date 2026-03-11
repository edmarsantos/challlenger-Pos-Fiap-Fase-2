package soat_fiap.siaes.application.useCase.vehicle;

import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

public class FindAllVehicleUseCase {
    private final VehicleGateway gateway;

    public FindAllVehicleUseCase(VehicleGateway gateway) {
        this.gateway = gateway;
    }

    public PageResponse<VehicleResponse> execute(int page, int size) {
        return gateway.findAll(page, size);
    }
}
