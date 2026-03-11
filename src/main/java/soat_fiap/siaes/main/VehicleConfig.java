package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.application.useCase.vehicle.*;
import soat_fiap.siaes.infrastructure.gateways.vehicle.VehicleRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.vehicle.repository.VehicleJpaRepository;

@Configuration
public class VehicleConfig {
    @Bean
    CreateVehicleUseCase createVehicleUseCase(VehicleGateway gateway) {
        return new CreateVehicleUseCase(gateway);
    }

    @Bean
    DeleteVehicleUseCase deleteVehicleUseCase(VehicleGateway gateway) {
        return new DeleteVehicleUseCase(gateway);
    }

    @Bean
    UpdateVehicleUseCase updateVehicleUseCase(VehicleGateway gateway) {
        return new UpdateVehicleUseCase(gateway);
    }

    @Bean
    FindByIdVehicleUseCase findByIdVehicleUseCase(VehicleGateway gateway) {
        return new FindByIdVehicleUseCase(gateway);
    }

    @Bean
    FindAllVehicleUseCase findAllVehicleUseCase(VehicleGateway gateway) {
        return new FindAllVehicleUseCase(gateway);
    }

    @Bean
    FindByPlateVehicleUseCase findByPlateVehicleUseCase(VehicleGateway gateway) {
        return new FindByPlateVehicleUseCase(gateway);
    }

    @Bean
    VehicleGateway vehicleGateway(VehicleJpaRepository repository) {
        return new VehicleRepositoryGateway(repository);
    }
}
