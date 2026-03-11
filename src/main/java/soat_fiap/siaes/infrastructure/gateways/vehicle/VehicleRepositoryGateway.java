package soat_fiap.siaes.infrastructure.gateways.vehicle;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.infrastructure.persistence.vehicle.repository.VehicleJpaRepository;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

public class VehicleRepositoryGateway implements VehicleGateway {
    private final VehicleJpaRepository repository;

    public VehicleRepositoryGateway(VehicleJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public VehicleResponse persist(VehicleDomain domain) {
        VehicleEntity item = VehicleMapper.toEntity(domain);
        VehicleEntity savedEntity = repository.save(item);
        return VehicleMapper.toResponse(savedEntity);
    }

    @Override
    public boolean existsByPlate(String plate) {
        return this.repository.existsByPlate(plate);
    }

    @Override
    public boolean existsById(UUID id) {
        return this.repository.existsById(id);
    }

    @Override
    public boolean existsByPlateAndIdNot(String plate, UUID id) {
        return this.repository.existsByPlateAndIdNot(plate, id);
    }

    @Override
    public void deleteById(UUID id) {
        this.repository.deleteById(id);
    }

    @Override
    public VehicleResponse findByIdResponse(UUID id) {
        return VehicleMapper.toResponse(this.findById(id));
    }

    @Override
    public PageResponse<VehicleResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<VehicleEntity> entityPage = repository.findAll(pageable);

        List<VehicleResponse> responses = entityPage.getContent()
                .stream()
                .map(VehicleMapper::toResponse)
                .toList();

        return new PageResponse<>(
                responses,
                entityPage.getNumber(),
                entityPage.getSize(),
                entityPage.getTotalElements(),
                entityPage.getTotalPages());
    }

    @Override
    public VehicleResponse findByPlate(String plate) {
        return VehicleMapper.toResponse(this.findByPlateIgnoreCase(plate));
    }

    public VehicleEntity findByPlateIgnoreCase(String plate) {
        return repository.findByPlateIgnoreCase(plate)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException(
                        "Veiculo não encontrado by placa: " + plate));
    }

    private VehicleEntity findById(UUID id) {
        return this.repository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Veiculo não encontrado"));
    }
}
