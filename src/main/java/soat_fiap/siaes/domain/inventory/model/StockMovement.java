package soat_fiap.siaes.domain.inventory.model;

import soat_fiap.siaes.domain.inventory.enums.MovementType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class StockMovement {

    private UUID id;
    private UUID partId;
    private UUID orderId;
    private LocalDateTime createdAt = LocalDateTime.now();
    private MovementType type;
    private Integer quantity;
    private Integer balanceBefore;
    private Integer balanceAfter;
    private BigDecimal unitPrice;
    private BigDecimal totalValue;

    public StockMovement(UUID partId, MovementType type, Integer quantity, Integer balanceBefore, Integer balanceAfter, BigDecimal unitPrice, UUID orderId) {
        this.partId = partId;
        this.type = type;
        this.quantity = quantity;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.unitPrice = unitPrice;
        this.totalValue = calculateTotalPrice();
        this.orderId = orderId;
    }

    public BigDecimal calculateTotalPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public UUID getId() { return id; }
    public UUID getPartId() { return partId; }
    public UUID getOrderId() { return orderId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public MovementType getType() { return type; }
    public Integer getQuantity() { return quantity; }
    public Integer getBalanceBefore() { return balanceBefore; }
    public Integer getBalanceAfter() { return balanceAfter; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public BigDecimal getTotalValue() { return totalValue; }

    protected void setId(UUID id) { this.id = id; }
}
