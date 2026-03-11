package soat_fiap.siaes.infrastructure.persistence.orderActivity.entity;

import jakarta.persistence.*;
import lombok.Data;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;

import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "order_activities")
public class OrderActivityEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "service_order_id", nullable = false)
    private ServiceOrderEntity serviceOrder;

    @ManyToOne
    @JoinColumn(name = "service_labor_id", nullable = false)
    private ServiceLaborEntity serviceLabor;

    @OneToMany(
            mappedBy = "orderActivity",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItemEntity> orderItems;

    protected OrderActivityEntity() {}

    public OrderActivityEntity(UUID id, UUID serviceOrderId, UUID serviceLaborId) {
        this.id = id;
        this.serviceOrder = ServiceOrderEntity.reference(serviceOrderId);
        this.serviceLabor = ServiceLaborEntity.referente(serviceLaborId);
    }

    public static OrderActivityEntity reference(UUID id) {
        OrderActivityEntity entity = new OrderActivityEntity();
        entity.id = id;
        return entity;
    }

    public ServiceOrderEntity getServiceOrder() {
        return serviceOrder;
    }

    public ServiceLaborEntity getServiceLabor() {
        return serviceLabor;
    }

    public List<OrderItemEntity> getOrderItems() {
        return orderItems;
    }

    public UUID getId() {
        return id;
    }

    public void setServiceLabor(ServiceLaborEntity serviceLabor) {
        this.serviceLabor = serviceLabor;
    }

}