package soat_fiap.siaes.infrastructure.persistence.vehicle.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleJpaRepository extends JpaRepository<VehicleEntity, UUID> {
    VehicleEntity save(VehicleEntity vehicle);
    Optional<VehicleEntity> findById(UUID id);
    Page<VehicleEntity> findAll(Pageable pageable);
    void deleteById(UUID id);
    boolean existsByPlate(String plate);
    boolean existsById(UUID id);
    boolean existsByPlateAndIdNot(String plate, UUID id);
    Optional<VehicleEntity>findByPlateIgnoreCase(String plate);
}