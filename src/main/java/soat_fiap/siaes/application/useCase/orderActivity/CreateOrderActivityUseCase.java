package soat_fiap.siaes.application.useCase.orderActivity;

import jakarta.persistence.EntityNotFoundException;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.orderItem.CreateOrderItemUseCase;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.AddOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;

import java.util.UUID;


public class CreateOrderActivityUseCase {

    private final OrderActivityGateway gateway;
    private final CreateOrderItemUseCase createOrderItemUseCase;
    private final ServiceLaborGateway serviceLaborGateway;
    private final ServiceOrderGateway serviceOrderGateway;

    public CreateOrderActivityUseCase(
            OrderActivityGateway gateway,
            CreateOrderItemUseCase createOrderItemUseCase,
            ServiceLaborGateway serviceLaborGateway,
            ServiceOrderGateway serviceOrderGateway
    ) {
        this.gateway = gateway;
        this.createOrderItemUseCase = createOrderItemUseCase;
        this.serviceLaborGateway = serviceLaborGateway;
        this.serviceOrderGateway = serviceOrderGateway;
    }

    public OrderActivityResponse execute(AddOrderActivityRequest request) {

        validarDados(request.serviceOrderId(), request.serviceLaborId());

        OrderActivityDomain activity = gateway.persist(
                new OrderActivityDomain(
                        request.serviceOrderId(),
                        request.serviceLaborId()
                )
        );

        request.items()
                .stream()
                .map(item -> new AddOrderItemRequest(
                        activity.getId(),
                        item.itemId(),
                        item.quantity()
                ))
                .forEach(createOrderItemUseCase::execute);

        return gateway.findByIdResponse(activity.getId());
    }

    private void validarDados(UUID serviceOrderId, UUID serviceLaborId) {

        if (!serviceOrderGateway.existsById(serviceOrderId)) {
            throw new EntityNotFoundException("Ordem de serviço informada inválida");
        }

        if (!serviceLaborGateway.existsById(serviceLaborId)) {
            throw new EntityNotFoundException("Serviço informado inválido");
        }
    }
}

