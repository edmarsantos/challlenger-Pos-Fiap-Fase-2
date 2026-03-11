package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.stockmovement;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.StockMovementEntity;

import java.util.UUID;

@Repository
public interface StockMovementJpaRepository extends JpaRepository<StockMovementEntity, UUID> {
    Page<StockMovementEntity> findByPartId(UUID partId, Pageable pageable);
}
