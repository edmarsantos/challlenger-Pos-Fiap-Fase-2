package soat_fiap.siaes.infrastructure.persistence.orderActivity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderActivityJpaRepository extends JpaRepository<OrderActivityEntity, UUID> {
    Optional<OrderActivityEntity> findById(UUID id);
    OrderActivityEntity save(OrderActivityEntity item);
    void delete(OrderActivityEntity item);
    void deleteById(UUID id);
    List<OrderActivityEntity> findByServiceOrderId(UUID orderId);
}
