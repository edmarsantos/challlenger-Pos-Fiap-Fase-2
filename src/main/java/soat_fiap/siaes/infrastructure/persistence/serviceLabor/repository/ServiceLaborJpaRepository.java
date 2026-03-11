package soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServiceLaborJpaRepository extends JpaRepository<ServiceLaborEntity, UUID> {
    boolean existsByDescription(String description);
    boolean existsByDescriptionAndIdNot(String description, UUID id);
    Optional<ServiceLaborEntity> findByDescription(String description);
    Optional<ServiceLaborEntity> findById(UUID uuid);
    Page<ServiceLaborEntity> findAll(Pageable pageable);
    ServiceLaborEntity save(ServiceLaborEntity labor);
    void delete(ServiceLaborEntity serviceLabor);
}
