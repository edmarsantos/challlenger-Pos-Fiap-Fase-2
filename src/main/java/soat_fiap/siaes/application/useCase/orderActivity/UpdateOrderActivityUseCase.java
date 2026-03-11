package soat_fiap.siaes.application.useCase.orderActivity;

import jakarta.persistence.EntityNotFoundException;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.useCase.orderItem.CreateOrderItemUseCase;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.AddOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;

import java.util.UUID;

public class UpdateOrderActivityUseCase {
    private final OrderActivityGateway gateway;
    private final CreateOrderItemUseCase createOrderItemUseCase;
    private final ServiceLaborGateway serviceLaborGateway;

    public UpdateOrderActivityUseCase(OrderActivityGateway gateway, CreateOrderItemUseCase createOrderItemUseCase, ServiceLaborGateway serviceLaborGateway) {
        this.gateway = gateway;
        this.createOrderItemUseCase = createOrderItemUseCase;
        this.serviceLaborGateway = serviceLaborGateway;
    }

    public OrderActivityResponse execute(UUID id, AddOrderActivityRequest request) {
        if(gateway.existsById(id)){
            throw new EntityNotFoundException("Order activity inválido");
        }

        if(serviceLaborGateway.existsById(request.serviceLaborId())){
            throw new EntityNotFoundException("Serviço informado inválido");
        }

        OrderActivityDomain activity = this.gateway.persist(
                new OrderActivityDomain(
                        id,
                        request.serviceOrderId(),
                        request.serviceOrderId()
                )
        );

        if(request.items() != null && !request.items().isEmpty()){
            for(AddOrderItemRequest itemRequest : request.items()){
                AddOrderItemRequest supplyWithItemId = new AddOrderItemRequest(
                        activity.getId(),
                        itemRequest.itemId(),
                        itemRequest.quantity()
                );
                createOrderItemUseCase.execute(supplyWithItemId);
            }
        }

        return gateway.findByIdResponse(activity.getId());
    }
}
