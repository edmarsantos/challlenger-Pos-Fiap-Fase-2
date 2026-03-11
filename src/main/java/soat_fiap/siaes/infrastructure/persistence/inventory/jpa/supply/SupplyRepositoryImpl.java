package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.supply;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;
import soat_fiap.siaes.infrastructure.persistence.inventory.mappers.SupplyMapper;
import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class SupplyRepositoryImpl implements SupplyGateway {

    private final SupplyJpaRepository supplyJpaRepository;

    @Override
    public Supply save(Supply supply) {
        SupplyEntity entity = SupplyMapper.toEntity(supply);
        SupplyEntity saved = supplyJpaRepository.save(entity);
        return SupplyMapper.toDomain(saved);
    }

    @Override
    public PageResponse<Supply> findAll(PaginationRequest request) {

        Sort sort = Sort.unsorted();
        if (request.sortBy() != null && !request.sortBy().isBlank()) {
            Sort.Direction dir = "DESC".equalsIgnoreCase(request.direction())
                    ? Sort.Direction.DESC
                    : Sort.Direction.ASC;

            sort = Sort.by(dir, request.sortBy());
        }

        Pageable pageable = PageRequest.of(request.page(), request.size(), sort);

        Page<SupplyEntity> page = supplyJpaRepository.findAll(pageable);

        List<Supply> supplies = page.getContent()
                .stream()
                .map(SupplyMapper::toDomain)
                .toList();

        return new PageResponse<>(
                supplies,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @Override
    public Optional<Supply> findById(UUID id) {
        return supplyJpaRepository.findById(id)
                .map(SupplyMapper::toDomain);
    }

    @Override
    public boolean existsById(UUID id) {
        return supplyJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {
        supplyJpaRepository.deleteById(id);
    }

    public List<Supply> findAll() {
        return supplyJpaRepository.findAll()
                .stream()
                .map(SupplyMapper::toDomain)
                .toList();
    }
}

