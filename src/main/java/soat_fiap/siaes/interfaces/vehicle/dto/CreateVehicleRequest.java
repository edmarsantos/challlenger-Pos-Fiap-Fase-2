package soat_fiap.siaes.interfaces.vehicle.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.shared.validation.BrazilianLicensePlate;

import java.util.UUID;

public record CreateVehicleRequest(
        @NotBlank(message = "A placa é obrigatória")
        @BrazilianLicensePlate
        String plate,

        @NotBlank(message = "A marca é obrigatória")
        String brand,

        @NotBlank(message = "O modelo é obrigatório")
        String model,

        @NotNull(message = "O ano é obrigatório")
        Integer year

) {
    public VehicleEntity toModel() {
        return new VehicleEntity(plate, brand, model, year);
    }

    public VehicleDomain toDomain() {
        return new VehicleDomain(
                null,
                plate,
                brand,
                model,
                year
        );
    }
}