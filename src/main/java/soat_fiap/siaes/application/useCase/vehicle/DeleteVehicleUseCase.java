package soat_fiap.siaes.application.useCase.vehicle;

import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;

import java.util.UUID;

public class DeleteVehicleUseCase {
    private final VehicleGateway gateway;

    public DeleteVehicleUseCase(VehicleGateway gateway) {
        this.gateway = gateway;
    }

    public void execute(UUID id) {
        if(!gateway.existsById(id)){
            throw new IllegalArgumentException("Veiculo informado não existe");
        }
        gateway.deleteById(id);

    }
}
