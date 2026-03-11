package soat_fiap.siaes.application.useCase.vehicle;

import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.interfaces.vehicle.dto.UpdateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

public class UpdateVehicleUseCase {
    private final VehicleGateway gateway;

    public UpdateVehicleUseCase(VehicleGateway gateway) {
        this.gateway = gateway;
    }

    public VehicleResponse execute(UUID id, UpdateVehicleRequest request) {
        if(!gateway.existsById(id)){
            throw new IllegalArgumentException("Veiculo informado não existe");
        }
        if(gateway.existsByPlateAndIdNot(request.plate(), id)){
            throw new IllegalArgumentException("A placa '" + request.plate() + "' já está em uso.");
        }
        return this.gateway.persist(
                new VehicleDomain(
                        id,
                        request.plate(),
                        request.brand(),
                        request.model(),
                        request.year()
                )
        );
    }
}
