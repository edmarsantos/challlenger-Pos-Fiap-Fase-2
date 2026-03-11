package soat_fiap.siaes.interfaces.orderItem.dto;

import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemResponse(
        UUID id,
        String ean,
        String name,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
) {
    public OrderItemResponse(OrderItemEntity supply) {
        this(
                supply.getId(),
                supply.getPartStock().getEan(),
                supply.getPartStock().getName(),
                supply.getQuantity(),
                supply.getUnitPrice(),
                supply.getTotalPrice()
        );
    }
}
