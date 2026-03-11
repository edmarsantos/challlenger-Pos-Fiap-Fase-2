package soat_fiap.siaes.application.validator;

import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.useCase.inventory.item.GetItemByIdUseCase;
import soat_fiap.siaes.application.useCase.inventory.supply.GetSupplyByIdUseCase;
import soat_fiap.siaes.application.useCase.user.FindByDocumentUseCase;
import soat_fiap.siaes.application.useCase.vehicle.FindByPlateVehicleUseCase;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderRequest;

public class CreateServiceOrderValidator {

    private final FindByDocumentUseCase findByDocumentUseCase;
    private final FindByPlateVehicleUseCase findByPlateVehicleUseCase;
    private final ServiceLaborGateway serviceLaborGateway;
    private final GetItemByIdUseCase getItemByIdUseCase;

    public CreateServiceOrderValidator(
            FindByDocumentUseCase findByDocumentUseCase,
            FindByPlateVehicleUseCase findByPlateVehicleUseCase,
            ServiceLaborGateway serviceLaborGateway,
            GetItemByIdUseCase getItemByIdUseCase
    ) {
        this.findByDocumentUseCase = findByDocumentUseCase;
        this.findByPlateVehicleUseCase = findByPlateVehicleUseCase;
        this.serviceLaborGateway = serviceLaborGateway;
        this.getItemByIdUseCase = getItemByIdUseCase;
    }

    public void validate(ServiceOrderRequest request) {
        findByDocumentUseCase.execute(request.userDocument());
        findByPlateVehicleUseCase.execute(request.vehiclePlate());

        if (request.orderActivities() == null || request.orderActivities().isEmpty()) {
            return;
        }

        request.orderActivities().forEach(activity -> {

            if (!serviceLaborGateway.existsById(activity.serviceLaborId())) {
                throw new IllegalArgumentException("Serviço informado inválido");
            }

            if (activity.items() == null || activity.items().isEmpty()) {
                return;
            }

            activity.items().forEach(activityItem -> {

                if (activityItem.quantity() == null || activityItem.quantity() <= 0) {
                    throw new IllegalArgumentException("Quantidade deve ser maior que zero");
                }

                Item item = getItemByIdUseCase.execute(activityItem.itemId());

                if (item.getUnitPrice() == null || item.getUnitPrice().signum() <= 0) {
                    throw new IllegalArgumentException("Preço unitário inválido");
                }
            });
        });
    }
}