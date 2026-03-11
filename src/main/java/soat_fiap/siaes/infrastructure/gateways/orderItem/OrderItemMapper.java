package soat_fiap.siaes.infrastructure.gateways.orderItem;

import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

public class OrderItemMapper {

    public static OrderItemDomain toDomain(OrderItemEntity entity) {
        if (entity == null) {
            return null;
        }
        return OrderItemDomain.restore(
                entity.getId(),
                entity.getPartStock().getId(),
                entity.getOrderActivity().getId(),
                entity.getQuantity(),
                entity.getUnitPrice()
        );
    }

    public static OrderItemEntity toEntity(
            OrderItemDomain domain
    ) {
        if (domain == null) {
            return null;
        }
        return new OrderItemEntity(
                domain.getId(),
                domain.getOrderActivityId(),
                domain.getStockItemId(),
                domain.getQuantity(),
                domain.getUnitPrice()
        );
    }

    public static OrderItemResponse toResponse(OrderItemEntity entity) {
        return new OrderItemResponse(
                entity.getId(),
                entity.getPartStock().getEan(),
                entity.getPartStock().getName(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                entity.getTotalPrice()
        );
    }
}