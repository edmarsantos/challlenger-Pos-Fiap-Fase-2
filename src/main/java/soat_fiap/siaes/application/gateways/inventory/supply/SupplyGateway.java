package soat_fiap.siaes.application.gateways.inventory.supply;

import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.Optional;
import java.util.UUID;

public interface SupplyGateway {
    Supply save(Supply supply);
    PageResponse<Supply> findAll(PaginationRequest request);
    Optional<Supply> findById(UUID id);
    boolean existsById(UUID id);
    void deleteById(UUID id);
}
