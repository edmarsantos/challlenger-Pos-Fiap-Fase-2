package soat_fiap.siaes.interfaces.orderActivity.dto;

import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public record OrderActivityResponse(
        UUID id,
        ServiceLaborResponse serviceLabor,
        List<OrderItemResponse> supplies
) {
    public OrderActivityResponse(OrderActivityEntity item) {
        this(
                item.getId(),
                new ServiceLaborResponse(item.getServiceLabor()),
                item.getOrderItems() != null ? item.getOrderItems().stream()
                        .map(OrderItemResponse::new)
                        .collect(Collectors.toList())
                        : List.of()
        );
    }
}