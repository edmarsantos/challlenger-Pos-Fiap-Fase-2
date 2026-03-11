package soat_fiap.siaes.infrastructure.persistence.orderItem.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderItemJpaRepository extends JpaRepository<OrderItemEntity, UUID> {
    Optional<OrderItemEntity> findById(UUID id);
    OrderItemEntity save(OrderItemEntity orderItem);
    void delete(OrderItemEntity orderItem);
    void deleteById(UUID id);
    List<OrderItemEntity> findAllByOrderActivityId(UUID orderActivityId);
    Page<OrderItemEntity> findAll(Pageable pageable);
}
