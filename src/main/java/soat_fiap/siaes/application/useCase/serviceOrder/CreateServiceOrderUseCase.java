package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.orderActivity.CreateOrderActivityUseCase;
import soat_fiap.siaes.application.useCase.user.FindByDocumentUseCase;
import soat_fiap.siaes.application.useCase.vehicle.FindByPlateVehicleUseCase;
import soat_fiap.siaes.application.validator.CreateServiceOrderValidator;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.AddOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderActivity.dto.CreateOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderRequest;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

public class CreateServiceOrderUseCase {

    private final ServiceOrderGateway gateway;
    private final FindByDocumentUseCase findByDocumentUseCase;
    private final FindByPlateVehicleUseCase findByPlateVehicleUseCase;
    private final CreateOrderActivityUseCase createOrderActivityUseCase;
    private final CreateServiceOrderValidator validator;

    public CreateServiceOrderUseCase(
            ServiceOrderGateway gateway,
            FindByDocumentUseCase findByDocumentUseCase,
            FindByPlateVehicleUseCase findByPlateVehicleUseCase,
            CreateOrderActivityUseCase createOrderActivityUseCase, CreateServiceOrderValidator validator
    ) {
        this.gateway = gateway;
        this.findByDocumentUseCase = findByDocumentUseCase;
        this.findByPlateVehicleUseCase = findByPlateVehicleUseCase;
        this.createOrderActivityUseCase = createOrderActivityUseCase;
        this.validator = validator;
    }

    public ServiceOrderResponse execute(ServiceOrderRequest request) {
        validator.validate(request);

        UserDomain user = findByDocumentUseCase.execute(request.userDocument());
        VehicleResponse vehicle = findByPlateVehicleUseCase.execute(request.vehiclePlate());

        ServiceOrderDomain order = gateway.persist(
                new ServiceOrderDomain(
                        user.getId(),
                        vehicle.id(),
                        ServiceOrderStatus.RECEBIDA
                )
        );

        request.orderActivities()
                .stream()
                .map(activity -> toAddOrderActivityRequest(activity, order.getId()))
                .forEach(createOrderActivityUseCase::execute);

        return gateway.findByIdResponseForce(order.getId());
    }

    private AddOrderActivityRequest toAddOrderActivityRequest(
            CreateOrderActivityRequest activity,
            UUID serviceOrderId
    ) {
        return new AddOrderActivityRequest(
                serviceOrderId,
                activity.serviceLaborId(),
                activity.items().stream()
                        .map(item -> new AddOrderItemRequest(
                                null,
                                item.itemId(),
                                item.quantity()
                        ))
                        .toList()
        );
    }
}

