package soat_fiap.siaes.application.useCase.inventory.stockmovement;

import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.UUID;

public class ListStockMovementsByPartUseCase {

    private final StockMovementGateway stockMovementGateway;

    public ListStockMovementsByPartUseCase(StockMovementGateway stockMovementGateway) {
        this.stockMovementGateway = stockMovementGateway;
    }

    public PageResponse<StockMovement> execute(UUID partId, PaginationRequest request) {
        if (partId == null) {
            throw new IllegalArgumentException("Id da peça não pode ser nulo");
        }
        if (request == null) {
            throw new IllegalArgumentException("Paginação não pode ser nulo");
        }
        return stockMovementGateway.findByPartId(partId, request);
    }


}
