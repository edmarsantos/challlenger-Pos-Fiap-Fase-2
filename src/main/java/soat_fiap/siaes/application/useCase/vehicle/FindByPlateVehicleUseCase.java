package soat_fiap.siaes.application.useCase.vehicle;

import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

public class FindByPlateVehicleUseCase {
    private final VehicleGateway gateway;

    public FindByPlateVehicleUseCase(VehicleGateway gateway) {
        this.gateway = gateway;
    }

    public VehicleResponse execute(String plate) {
        return gateway.findByPlate(plate);
    }
}
