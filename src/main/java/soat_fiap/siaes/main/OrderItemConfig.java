package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.application.useCase.inventory.item.GetItemByIdUseCase;
import soat_fiap.siaes.application.useCase.inventory.supply.GetSupplyByIdUseCase;
import soat_fiap.siaes.application.useCase.orderActivity.FindByIdOrderActivityUseCase;
import soat_fiap.siaes.application.useCase.orderItem.*;
import soat_fiap.siaes.infrastructure.gateways.orderItem.OrderItemRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.orderItem.repository.OrderItemJpaRepository;

@Configuration
public class OrderItemConfig {
    @Bean
    CreateOrderItemUseCase createOrderItemInteractor(OrderItemGateway gateway, GetItemByIdUseCase getItemByIdUseCase, FindByIdOrderActivityUseCase findByIdOrderActivityInteracto) {
        return new CreateOrderItemUseCase(gateway, getItemByIdUseCase, findByIdOrderActivityInteracto);
    }

    @Bean
    UpdateOrderItemUseCase updateOrderItemInteractor(OrderItemGateway gateway, GetSupplyByIdUseCase getSupplyByIdInteractor) {
        return new UpdateOrderItemUseCase(gateway, getSupplyByIdInteractor);
    }

    @Bean
    DeleteOrderItemUseCase deleteOrderItemInteractor(OrderItemGateway gateway) {
        return new DeleteOrderItemUseCase(gateway);
    }

    @Bean
    FindAllByOrderUseCase findAllByOrderActivity(OrderItemGateway gateway) {
        return new FindAllByOrderUseCase(gateway);
    }

    @Bean
    FindByIdOrderItemUseCase findByIdOrderItemInteractor(OrderItemGateway gateway) {
        return new FindByIdOrderItemUseCase(gateway);
    }

    @Bean
    FindAllOrderItemlUseCase findAllInteractor(OrderItemGateway gateway) {
        return new FindAllOrderItemlUseCase(gateway);
    }

    @Bean
    OrderItemGateway orderItemGateway(OrderItemJpaRepository repository) {
        return new OrderItemRepositoryGateway(repository);
    }
}
