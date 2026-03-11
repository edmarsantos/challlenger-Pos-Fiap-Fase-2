package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.part;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PartJpaRepository extends JpaRepository<PartEntity, UUID>
 {

     Optional<PartEntity> findByEan(String ean);

    @Query("SELECT p FROM PartEntity  p WHERE p.minimumStockQuantity IS NOT NULL and p.quantity < p.minimumStockQuantity")
    List<PartEntity> findPartsBelowMinimumStock();
    boolean existsByEan(String ean);
    boolean existsByEanAndIdNot(String ean, UUID id);



 }
