package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.stockmovement;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.infrastructure.persistence.inventory.mappers.StockMovementMapper;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class StockMovementRepositoryImpl implements StockMovementGateway {

    private final StockMovementJpaRepository jpa;

    @Override
    public PageResponse<StockMovement> findAll(PaginationRequest request) {
        var pageable = PageRequest.of(
                request.page(), request.size(),
                sort(request.sortBy(), request.direction())
        );

        var page = jpa.findAll(pageable);

        var items = page.getContent().stream()
                .map(StockMovementMapper::toDomain)
                .toList();

        return new PageResponse<>(
                items, page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @Override
    public PageResponse<StockMovement> findByPartId(UUID partId, PaginationRequest request) {
        var pageable = PageRequest.of(
                request.page(), request.size(),
                sort(request.sortBy(), request.direction())
        );

        var page = jpa.findByPartId(partId, pageable);

        var items = page.getContent().stream()
                .map(StockMovementMapper::toDomain)
                .toList();

        return new PageResponse<>(
                items, page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @Override
    public StockMovement save(StockMovement movement) {
        var saved = jpa.save(StockMovementMapper.toEntity(movement));
        return StockMovementMapper.toDomain(saved);
    }

    private Sort sort(String sortBy, String direction) {
        return "DESC".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
    }
}