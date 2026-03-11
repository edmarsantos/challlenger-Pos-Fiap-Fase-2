package soat_fiap.siaes.interfaces.inventory.dto.stockmovement;

import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.model.StockMovement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record StockMovementResponse(
        UUID id,
        UUID partId,
        MovementType type,
        Integer quantity,
        Integer balanceAfter,
        Integer balanceBefore,
        BigDecimal unitPrice,
        BigDecimal totalValue,
        LocalDateTime createdAt,
        UUID orderId
) {
    public static StockMovementResponse fromDomain(StockMovement m) {
        return new StockMovementResponse(
                m.getId(), m.getPartId(), m.getType(), m.getQuantity(),
                m.getBalanceAfter(), m.getBalanceBefore(),
                m.getUnitPrice(), m.getTotalValue(),
                m.getCreatedAt(), m.getOrderId()
        );
    }
}
