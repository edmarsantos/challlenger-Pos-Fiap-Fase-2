package soat_fiap.siaes.infrastructure.persistence.orderItem.entity;

import jakarta.persistence.*;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;


import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "order_items")
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "order_activity_id", nullable = false)
    private OrderActivityEntity orderActivity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "part_stock_id")
    private PartEntity partStock;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    protected OrderItemEntity() {}

    public OrderItemEntity(
            UUID id,
            UUID orderActivityId,
            UUID stockItemId,
            Integer quantity,
            BigDecimal unitPrice
    ) {
        this.id = id;
        this.orderActivity = OrderActivityEntity.reference(orderActivityId);
        this.partStock = PartEntity.reference(stockItemId);
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTotalPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public UUID getId() {
        return id;
    }

    public OrderActivityEntity getOrderActivity() {
        return orderActivity;
    }

    public PartEntity getPartStock() {
        return partStock;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}

