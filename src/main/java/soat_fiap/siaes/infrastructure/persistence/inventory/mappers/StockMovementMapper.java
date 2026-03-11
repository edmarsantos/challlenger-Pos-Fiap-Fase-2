package soat_fiap.siaes.infrastructure.persistence.inventory.mappers;

import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.StockMovementEntity;


public final class StockMovementMapper {

    private StockMovementMapper(){}

    public static StockMovementEntity toEntity(StockMovement m) {
        return StockMovementEntity.builder()
                .id(m.getId())
                .partId(m.getPartId())
                .orderId(m.getOrderId())
                .createdAt(m.getCreatedAt())
                .type(m.getType())
                .quantity(m.getQuantity())
                .balanceBefore(m.getBalanceBefore())
                .balanceAfter(m.getBalanceAfter())
                .unitPrice(m.getUnitPrice())
                .totalValue(m.getTotalValue())
                .build();
    }

    public static StockMovement toDomain(StockMovementEntity e) {
        StockMovement m = new StockMovement(
                e.getPartId(),
                e.getType(),
                e.getQuantity(),
                e.getBalanceBefore(),
                e.getBalanceAfter(),
                e.getUnitPrice(),
                e.getOrderId()
        );

        try {
            var method = StockMovement.class.getDeclaredMethod("setId", java.util.UUID.class);
            method.setAccessible(true);
            method.invoke(m, e.getId());
        } catch (Exception ex) {
            throw new IllegalStateException("Não foi possível setar ID em StockMovement", ex);
        }

        return m;
    }
}
