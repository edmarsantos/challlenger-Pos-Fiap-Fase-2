package soat_fiap.siaes.domain.orderItem;

import java.math.BigDecimal;
import java.util.UUID;

public class OrderItemDomain {

    private UUID id;
    private UUID stockItemId;
    private UUID orderActivityId;
    private int quantity;
    private BigDecimal unitPrice;

    public OrderItemDomain(UUID stockItemId, UUID orderActivityId, int quantity, BigDecimal unitPrice) {
        this.stockItemId = stockItemId;
        this.orderActivityId = orderActivityId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public OrderItemDomain(
            UUID id,
            UUID stockItemId,
            UUID orderActivityId,
            int quantity,
            BigDecimal unitPrice
    ) {
        this.id = id;
        this.stockItemId = stockItemId;
        this.orderActivityId = orderActivityId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public static OrderItemDomain restore(
            UUID id,
            UUID stockItemId,
            UUID orderActivityId,
            int quantity,
            BigDecimal unitPrice
    ) {
        return new OrderItemDomain(id, stockItemId, orderActivityId, quantity, unitPrice);
    }

    public BigDecimal totalPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public UUID getId() {
        return id;
    }

    public UUID getStockItemId() {
        return stockItemId;
    }

    public UUID getOrderActivityId() {
        return orderActivityId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void updateStockItemAndQuantity(UUID stockItemId, Integer quantity) {
        this.stockItemId = stockItemId;
        this.quantity = quantity;
    }

    public void updateUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}