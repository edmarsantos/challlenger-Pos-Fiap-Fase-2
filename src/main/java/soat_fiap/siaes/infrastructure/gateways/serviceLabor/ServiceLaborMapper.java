package soat_fiap.siaes.infrastructure.gateways.serviceLabor;

import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

public class ServiceLaborMapper {
    /* Entity -> Domain */
    public static ServiceLaborDomain toDomain(ServiceLaborEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ServiceLaborDomain(
                entity.getId(),
                entity.getDescription(),
                entity.getLaborCost());
    }

    /* Domain -> Entity */
    public static ServiceLaborEntity toEntity(
            ServiceLaborDomain domain) {
        if (domain == null) {
            return null;
        }
        return new ServiceLaborEntity(
                domain.getId(),
                domain.getDescription(),
                domain.getLaborCost());
    }

    /* Entity -> Response */
    public static ServiceLaborResponse toResponse(ServiceLaborEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ServiceLaborResponse(
                entity.getId().toString(),
                entity.getDescription(),
                entity.getLaborCost());
    }
}
