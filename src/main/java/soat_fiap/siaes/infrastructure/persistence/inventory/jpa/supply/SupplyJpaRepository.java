package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.supply;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;

import java.util.UUID;

@Repository
public interface SupplyJpaRepository  extends JpaRepository<SupplyEntity, UUID> {
}
