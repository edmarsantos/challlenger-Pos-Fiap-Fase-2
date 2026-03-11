package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.useCase.serviceLabor.*;
import soat_fiap.siaes.infrastructure.gateways.serviceLabor.ServiceLaborRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository.ServiceLaborJpaRepository;

@Configuration
public class ServiceLaborConfig {
    @Bean
    CreateServiceLaborUseCase createServiceLaborInteractor(ServiceLaborGateway gateway) {
        return new CreateServiceLaborUseCase(gateway);
    }
    @Bean
    DeleteServiceLaborUseCase deleteServiceLaborInteractor(ServiceLaborGateway gateway) {
        return new DeleteServiceLaborUseCase(gateway);
    }
    @Bean
    UpdateServiceLaborUseCase updateServiceLaborInteractor(ServiceLaborGateway gateway) {
        return new UpdateServiceLaborUseCase(gateway);
    }
    @Bean
    FindByIdServiceLaborUseCase findByIdServiceLaborInteractor(ServiceLaborGateway gateway) {
        return new FindByIdServiceLaborUseCase(gateway);
    }
    @Bean
    FindAllServiceLaborUseCase findAllServiceLaborInteractor(ServiceLaborGateway gateway) {
        return new FindAllServiceLaborUseCase(gateway);
    }
    @Bean
    ServiceLaborGateway serviceLaborGateway(ServiceLaborJpaRepository repository) {
        return new ServiceLaborRepositoryGateway(repository);
    }
}
