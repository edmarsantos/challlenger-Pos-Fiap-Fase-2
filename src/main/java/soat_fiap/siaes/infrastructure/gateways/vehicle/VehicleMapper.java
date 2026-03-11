package soat_fiap.siaes.infrastructure.gateways.vehicle;


import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

public class VehicleMapper {
    /* Entity -> Domain */
    public static VehicleDomain toDomain(VehicleEntity entity) {
        if (entity == null) {
            return null;
        }
        return new VehicleDomain(
                entity.getId(),
                entity.getPlate(),
                entity.getBrand(),
                entity.getModel(),
                entity.getYear()
        );
    }

    /* Domain -> Entity */
    public static VehicleEntity toEntity(
            VehicleDomain domain
    ) {
        if (domain == null) {
            return null;
        }
        return new VehicleEntity(
                domain.getId(),
                domain.getPlate(),
                domain.getBrand(),
                domain.getModel(),
                domain.getYear()
        );
    }

    public static VehicleResponse toResponse(VehicleEntity entity) {
        return new VehicleResponse(
                entity.getId(),
                entity.getPlate(),
                entity.getBrand(),
                entity.getModel(),
                entity.getYear()
        );
    }
}
