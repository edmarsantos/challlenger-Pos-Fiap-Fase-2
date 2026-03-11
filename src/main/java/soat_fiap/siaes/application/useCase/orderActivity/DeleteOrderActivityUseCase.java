package soat_fiap.siaes.application.useCase.orderActivity;

import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;

import java.util.UUID;

public class DeleteOrderActivityUseCase {
    private final OrderActivityGateway gateway;

    public DeleteOrderActivityUseCase(OrderActivityGateway gateway) {
        this.gateway = gateway;
    }

    public void execute(UUID activityId) {
        gateway.deleteById(activityId); // Hibernate via cascade remove os items
    }
}
