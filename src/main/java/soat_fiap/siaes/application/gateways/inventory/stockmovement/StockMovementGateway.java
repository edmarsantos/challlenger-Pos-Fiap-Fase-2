package soat_fiap.siaes.application.gateways.inventory.stockmovement;

import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.UUID;

public interface StockMovementGateway {
    PageResponse<StockMovement> findAll(PaginationRequest request);
    PageResponse<StockMovement> findByPartId(UUID partId, PaginationRequest request);
    StockMovement save(StockMovement stockMovement);
}
