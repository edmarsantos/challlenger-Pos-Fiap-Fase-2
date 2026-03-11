package soat_fiap.siaes.application.useCase.inventory.stockmovement;

import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

public class ListStockMovementsUseCase {

    private final StockMovementGateway stockMovementGateway;

    public ListStockMovementsUseCase(StockMovementGateway stockMovementGateway) {
        this.stockMovementGateway = stockMovementGateway;
    }

    public PageResponse<StockMovement> execute(PaginationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Paginação não pode ser nulo");
        }
        return stockMovementGateway.findAll(request);
    }

}
