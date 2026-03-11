package soat_fiap.siaes.application.useCase.vehicle;

import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

public class FindByIdVehicleUseCase {
    private final VehicleGateway gateway;

    public FindByIdVehicleUseCase(VehicleGateway gateway) {
        this.gateway = gateway;
    }

    public VehicleResponse execute(UUID id) {
        return this.gateway.findByIdResponse(id);
    }
}
