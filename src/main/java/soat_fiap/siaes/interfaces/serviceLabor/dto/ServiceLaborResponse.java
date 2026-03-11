package soat_fiap.siaes.interfaces.serviceLabor.dto;

import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;

import java.math.BigDecimal;

public record ServiceLaborResponse(
        String id,
        String description,
        BigDecimal laborCost
) {
    public ServiceLaborResponse(ServiceLaborEntity labor) {
        this(
                labor.getId().toString(),
                labor.getDescription(),
                labor.getLaborCost()
        );
    }
}
