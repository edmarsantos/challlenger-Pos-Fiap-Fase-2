package soat_fiap.siaes.infrastructure.gateways.serviceOrder;

import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.infrastructure.gateways.orderActivity.OrderActivityMapper;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

public class ServiceOrderMapper {
    public static ServiceOrderDomain toDomain(ServiceOrderEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ServiceOrderDomain(
                entity.getId(),
                entity.getVehicle().getId(),
                entity.getUser().getId(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getOrderStatus());
    }

    public static ServiceOrderEntity toEntity(ServiceOrderDomain domain) {
        if (domain == null) {
            return null;
        }
        return new ServiceOrderEntity(
                domain.getId(),
                domain.getVehicleId(),
                domain.getUserId(),
                domain.getStartTime(),
                domain.getEndTime(),
                domain.getStatus());
    }

    public static ServiceOrderResponse toResponse(ServiceOrderEntity entity) {
        return new ServiceOrderResponse(
                entity.getId().toString(),
                entity.getVehicle().getPlate(),
                entity.getUser().getName(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getDurationMinutes(),
                entity.getOrderStatus() != null ? entity.getOrderStatus().getDescricao() : null,
                entity.getOrderActivities() != null ? entity.getOrderActivities()
                        .stream()
                        .map(OrderActivityMapper::toResponse)
                        .toList() : java.util.Collections.emptyList());
    }
}