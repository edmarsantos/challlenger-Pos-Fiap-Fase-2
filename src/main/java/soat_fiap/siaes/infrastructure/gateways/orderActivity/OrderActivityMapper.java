package soat_fiap.siaes.infrastructure.gateways.orderActivity;

import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

public class OrderActivityMapper {
    public static OrderActivityDomain toDomain(OrderActivityEntity entity) {
        if (entity == null) return null;

        return new OrderActivityDomain(
                entity.getId(),
                entity.getServiceOrder().getId(),
                entity.getServiceLabor().getId()
        );
    }

    public static OrderActivityEntity toEntity(OrderActivityDomain domain) {
        if (domain == null) return null;
        return new OrderActivityEntity(
                domain.getId(),
                domain.getServiceOrderId(),
                domain.getServiceLaborId()
        );
    }

    public static OrderActivityResponse toResponse(OrderActivityEntity entity) {
        return new OrderActivityResponse(entity);
    }
}
