package soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.domain.AbstractAggregateRoot;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static java.time.Duration.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "service_orders")
public class ServiceOrderEntity extends AbstractAggregateRoot<ServiceOrderEntity> {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private VehicleEntity vehicle;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(nullable = false)
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ServiceOrderStatus orderStatus;

    @OneToMany(
            mappedBy = "serviceOrder",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderActivityEntity> orderActivities;

    public ServiceOrderEntity(UserEntity user, VehicleEntity vehicle, ServiceOrderStatus serviceOrderStatus) {
        this.user = user;
        this.vehicle = vehicle;
        this.orderStatus = serviceOrderStatus;
        this.startTime = LocalDateTime.now();
    }

    public ServiceOrderEntity(UUID id, UUID vehicleId, UUID userId, LocalDateTime startTime, LocalDateTime endTime, ServiceOrderStatus status) {
        this.id = id;
        this.vehicle = new VehicleEntity(vehicleId);
        this.user = new UserEntity(userId);
        this.startTime = startTime;
        this.endTime = endTime;
        this.orderStatus = status;
    }

    public static ServiceOrderEntity reference(UUID id) {
        ServiceOrderEntity entity = new ServiceOrderEntity();
        entity.id = id;
        return entity;
    }
    public Long getDurationMinutes() {
        if (startTime != null) {
            LocalDateTime effectiveEndTime = (endTime != null) ? endTime : LocalDateTime.now();
            return between(startTime, effectiveEndTime).toMinutes();
        }
        return null;
    }

    public void setUpdateStatus(ServiceOrderStatus status) {
        if (status == ServiceOrderStatus.FINALIZADA) {
            this.endTime = LocalDateTime.now();
        }
        this.orderStatus = status;
    }
}
