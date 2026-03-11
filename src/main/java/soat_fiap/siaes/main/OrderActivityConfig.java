package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.orderActivity.*;
import soat_fiap.siaes.application.useCase.orderItem.CreateOrderItemUseCase;
import soat_fiap.siaes.application.useCase.orderItem.DeleteOrderItemUseCase;
import soat_fiap.siaes.infrastructure.gateways.orderActivity.OrderActivityRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.repository.OrderActivityJpaRepository;

@Configuration
public class OrderActivityConfig {
    @Bean
    CreateOrderActivityUseCase createOrderActivityUseCase(
            OrderActivityGateway gateway,
            CreateOrderItemUseCase createOrderItemUseCase,
            ServiceLaborGateway serviceLaborGateway,
            ServiceOrderGateway serviceOrderGateway
    ) {
        return new CreateOrderActivityUseCase(gateway, createOrderItemUseCase, serviceLaborGateway, serviceOrderGateway);
    }

    @Bean
    UpdateOrderActivityUseCase updateOrderActivityUseCase(OrderActivityGateway gateway, CreateOrderItemUseCase createOrderItemUseCase, ServiceLaborGateway serviceLaborGateway) {
        return new UpdateOrderActivityUseCase(gateway, createOrderItemUseCase, serviceLaborGateway);
    }

    @Bean
    FindByIdOrderActivityUseCase findByIdOrderActivityUseCase(OrderActivityGateway gateway) {
        return new FindByIdOrderActivityUseCase(gateway);
    }

    @Bean
    FindByServiceOrderIdUseCase findByServiceOrderIdUseCase(OrderActivityGateway gateway) {
        return new FindByServiceOrderIdUseCase(gateway);
    }

    @Bean
    DeleteOrderActivityUseCase deleteOrderActivityUseCase(OrderActivityGateway gateway) {
        return new DeleteOrderActivityUseCase(gateway);
    }

    @Bean
    OrderActivityRepositoryGateway orderActivityRepositoryGateway(OrderActivityJpaRepository repository) {
        return new OrderActivityRepositoryGateway(repository);
    }
}
