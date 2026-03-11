package soat_fiap.siaes.application.useCase.vehicle;

import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

public class CreateVehicleUseCase {
    private final VehicleGateway gateway;

    public CreateVehicleUseCase(VehicleGateway gateway) {
        this.gateway = gateway;
    }

    public VehicleResponse execute(VehicleDomain domain) {
        if(gateway.existsByPlate(domain.getPlate())){
            throw new IllegalArgumentException("A placa '" + domain.getPlate() + "' já está em uso.");
        }
        return gateway.persist(domain);
    }
}
