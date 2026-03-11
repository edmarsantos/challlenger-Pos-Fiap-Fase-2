package soat_fiap.siaes.application.gateways.inventory.part;

import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PartGateway {
    Part save(Part part);
    PageResponse<Part> findAll(PaginationRequest request);
    Optional<Part> findById(UUID id);
    Optional<Part> findByEan(String ean);
    boolean existsById(UUID id);
    void deleteById(UUID id);
    boolean existsByEan(String ean);
    boolean existsByEanAndIdNot(String ean, UUID id);
    List<Part> findPartsBelowMinimumStock();
}
