package soat_fiap.siaes.application.useCase.orderItem;

import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.application.useCase.inventory.item.GetItemByIdUseCase;
import soat_fiap.siaes.application.useCase.orderActivity.FindByIdOrderActivityUseCase;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

public class CreateOrderItemUseCase {

    private final OrderItemGateway gateway;
    private final GetItemByIdUseCase getItemByIdUseCase;
    private final FindByIdOrderActivityUseCase findByIdOrderActivityUseCase;

    public CreateOrderItemUseCase(
            OrderItemGateway gateway,
            GetItemByIdUseCase getItemByIdUseCase,
            FindByIdOrderActivityUseCase findByIdOrderActivityUseCase
    ) {
        this.gateway = gateway;
        this.getItemByIdUseCase = getItemByIdUseCase;
        this.findByIdOrderActivityUseCase = findByIdOrderActivityUseCase;
    }

    public OrderItemResponse execute(AddOrderItemRequest request) {

        validarRequest(request);

        Item item = getItemByIdUseCase.execute(request.itemId());
        OrderActivityDomain activity =
                findByIdOrderActivityUseCase.findByIdDomain(request.orderActivityId());

        OrderItemDomain orderItem = new OrderItemDomain(
                item.getId(),
                activity.getId(),
                request.quantity(),
                item.getUnitPrice()
        );

        return gateway.persist(orderItem);
    }

    private void validarRequest(AddOrderItemRequest request) {

        if (request.quantity() == null || request.quantity() <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        if (request.itemId() == null) {
            throw new IllegalArgumentException("Item é obrigatório");
        }

        if (request.orderActivityId() == null) {
            throw new IllegalArgumentException("Atividade da ordem é obrigatória");
        }
    }
}
