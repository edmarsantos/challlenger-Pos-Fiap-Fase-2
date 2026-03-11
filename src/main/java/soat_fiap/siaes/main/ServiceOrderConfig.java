package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.helper.HelperUseCase;
import soat_fiap.siaes.application.useCase.inventory.item.GetItemByIdUseCase;
import soat_fiap.siaes.application.useCase.inventory.part.ProcessStockOperationUseCase;
import soat_fiap.siaes.application.useCase.orderActivity.CreateOrderActivityUseCase;
import soat_fiap.siaes.application.useCase.serviceOrder.*;
import soat_fiap.siaes.application.useCase.user.FindByDocumentUseCase;
import soat_fiap.siaes.application.useCase.vehicle.FindByPlateVehicleUseCase;
import soat_fiap.siaes.application.validator.CreateServiceOrderValidator;
import soat_fiap.siaes.infrastructure.gateways.serviceOrder.ServiceOrderRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.repository.ServiceOrderJpaRepository;

import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;
import java.time.LocalDateTime;

@Configuration
public class ServiceOrderConfig {

    // ------------------------------------------------------------
    // Gateway
    // ------------------------------------------------------------
    @Bean
    public ServiceOrderGateway serviceOrderGateway(
            ServiceOrderJpaRepository repository,
            HelperUseCase helperUseCase
    ) {
        return new ServiceOrderRepositoryGateway(repository, helperUseCase);
    }

    // ------------------------------------------------------------
    // UseCases (read)
    // ------------------------------------------------------------
    @Bean
    public FindAllServiceOrderUseCase findAllServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindAllServiceOrderUseCase(gateway);
    }

    @Bean
    public FindByIdServiceOrderUseCase findByIdServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindByIdServiceOrderUseCase(gateway);
    }

    @Bean
    public FindByUserDocumentServiceOrderUseCase findByUserDocumentServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindByUserDocumentServiceOrderUseCase(gateway);
    }

    @Bean
    public FindByUserIdServiceOrderUseCase findByUserIdServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindByUserIdServiceOrderUseCase(gateway);
    }

    @Bean
    public FindByVehicleIdServiceOrderUseCase findByVehicleIdServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindByVehicleIdServiceOrderUseCase(gateway);
    }

    @Bean
    public FindByVehiclePlaceServiceOrderUseCase findByVehiclePlaceServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindByVehiclePlaceServiceOrderUseCase(gateway);
    }

    @Bean
    public FindAllMeServiceOrderUseCase findAllMeServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new FindAllMeServiceOrderUseCase(gateway);
    }

    // ------------------------------------------------------------
    // Validator
    // ------------------------------------------------------------
    @Bean
    public CreateServiceOrderValidator createServiceOrderValidator(
            FindByDocumentUseCase findByDocumentUseCase,
            FindByPlateVehicleUseCase findByPlateVehicleUseCase,
            ServiceLaborGateway serviceLaborGateway,
            GetItemByIdUseCase getItemByIdUseCase
    ) {
        return new CreateServiceOrderValidator(
                findByDocumentUseCase,
                findByPlateVehicleUseCase,
                serviceLaborGateway,
                getItemByIdUseCase
        );
    }

    // ------------------------------------------------------------
    // UseCases (write)
    // ------------------------------------------------------------
    @Bean
    public CreateServiceOrderUseCase createServiceOrderUseCase(
            ServiceOrderGateway gateway,
            FindByDocumentUseCase findByDocumentUseCase,
            FindByPlateVehicleUseCase findByPlateVehicleUseCase,
            CreateOrderActivityUseCase createOrderActivityUseCase,
            CreateServiceOrderValidator validator
    ) {
        return new CreateServiceOrderUseCase(
                gateway,
                findByDocumentUseCase,
                findByPlateVehicleUseCase,
                createOrderActivityUseCase,
                validator
        );
    }

    @Bean
    public DeleteServiceOrderUseCase deleteServiceOrderUseCase(ServiceOrderGateway gateway) {
        return new DeleteServiceOrderUseCase(gateway);
    }

    /**
     * ✅ CORRIGIDO:
     * UpdateStatusServiceOrderUseCase agora precisa de 4 dependências:
     * - gateway
     * - helperUseCase
     * - processStockOperationUseCase
     * - eventPublisher (novo)
     */
    @Bean

    public UpdateStatusServiceOrderUseCase updateStatusServiceOrderUseCase(
            ServiceOrderGateway gateway,
            HelperUseCase helperUseCase,
            ProcessStockOperationUseCase processStockOperationUseCase,
            ServiceOrderEventPublisher eventPublisher,
            ServiceOrderTokenGateway serviceOrderTokenGateway
    ) {
        return new UpdateStatusServiceOrderUseCase(
                gateway,
                helperUseCase,
                processStockOperationUseCase,
                eventPublisher,
                serviceOrderTokenGateway
        );
    }
}
