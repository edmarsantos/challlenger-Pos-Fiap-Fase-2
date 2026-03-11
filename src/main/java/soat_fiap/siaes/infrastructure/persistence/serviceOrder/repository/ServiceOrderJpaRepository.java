package soat_fiap.siaes.infrastructure.persistence.serviceOrder.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;
import soat_fiap.siaes.domain.user.document.Document;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServiceOrderJpaRepository extends JpaRepository<ServiceOrderEntity, UUID> {
    @Query("SELECT o FROM ServiceOrderEntity o JOIN o.user u WHERE u.document = :cpfCnpj")
    Page<ServiceOrderEntity> findByUserDocumentValue(@Param("cpfCnpj") Document cpfCnpj, Pageable pageable);
    Page<ServiceOrderEntity> findByUserId(UUID userId, Pageable pageable);
    Page<ServiceOrderEntity> findByVehicleId(UUID vehicleId, Pageable pageable);
    Page<ServiceOrderEntity> findByVehiclePlateIgnoreCase(String plate, Pageable pageable);
    Page<ServiceOrderEntity> findAll(Pageable pageable);
    ServiceOrderEntity save(ServiceOrderEntity serviceOrder);
    void delete(ServiceOrderEntity order);

    @EntityGraph(attributePaths = {
            "user",
            "vehicle",
            "orderActivities",
            "orderActivities.orderItems",
            "orderActivities.orderItems.partStock"
    })
    Optional<ServiceOrderEntity> findById(UUID id);

    @Modifying
    @Transactional
    @Query("""
        update ServiceOrderEntity so
        set so.orderStatus = :status,
            so.endTime = :endTime
        where so.id = :id
    """)
    int updateStatus(
            @Param("id") UUID id,
            @Param("status") ServiceOrderStatus status,
            @Param("endTime") LocalDateTime endTime
    );
}
