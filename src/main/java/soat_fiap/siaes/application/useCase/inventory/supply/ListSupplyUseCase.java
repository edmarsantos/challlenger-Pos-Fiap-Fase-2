package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

public class ListSupplyUseCase {

    private final SupplyGateway supplyGateway;

    public ListSupplyUseCase(SupplyGateway supplyGateway) {
        this.supplyGateway = supplyGateway;
    }

    public PageResponse<Supply> execute(PaginationRequest request) {
        return supplyGateway.findAll(request);
    }
}
