package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.part;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.infrastructure.persistence.inventory.mappers.PartMapper;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class PartRepositoryImpl implements PartGateway {

    private final PartJpaRepository jpa;

    @Override
    public Part save(Part part) {

        var entity = PartMapper.toEntity(part);
        var saved = jpa.save(entity);

        return PartMapper.toDomain(saved);
    }

    @Override
    public Optional<Part> findById(UUID id) {
        return jpa.findById(id)
                .map(PartMapper::toDomain);
    }



    @Override
    public boolean existsById(UUID id) {

        return jpa.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {

        jpa.deleteById(id);
    }



    @Override
    public Optional<Part> findByEan(String ean) {
        return jpa.findByEan(ean)
                .map(PartMapper::toDomain);
    }

    @Override
    public boolean existsByEan(String ean) {
        return jpa.existsByEan(ean);
    }

    @Override
    public boolean existsByEanAndIdNot(String ean, UUID id) {
        return jpa.existsByEanAndIdNot(ean, id);
    }

    @Override
    public List<Part> findPartsBelowMinimumStock() {
        return jpa.findPartsBelowMinimumStock()
                .stream()
                .map(PartMapper::toDomain)
                .toList();
    }

    @Override
    public PageResponse<Part> findAll(PaginationRequest request) {

        Sort sort = Sort.unsorted();

        if (request.sortBy() != null && !request.sortBy().isBlank()) {
            Sort.Direction dir =
                    request.direction() != null && request.direction().equalsIgnoreCase("DESC")
                            ? Sort.Direction.DESC
                            : Sort.Direction.ASC;

            sort = Sort.by(dir, request.sortBy());
        }

        var pageable = PageRequest.of(request.page(), request.size(), sort);

        var result = jpa.findAll(pageable);

        var items = result.getContent().stream()
                .map(PartMapper::toDomain)
                .toList();


        return new PageResponse<>(
                items,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

}
