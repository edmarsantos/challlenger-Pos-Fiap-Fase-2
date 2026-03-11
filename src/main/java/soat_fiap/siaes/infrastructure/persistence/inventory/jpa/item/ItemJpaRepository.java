package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.ItemEntity;

import java.util.UUID;

@Repository
public interface ItemJpaRepository extends JpaRepository<ItemEntity, UUID> {
}
