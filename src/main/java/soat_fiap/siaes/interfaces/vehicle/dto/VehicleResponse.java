package soat_fiap.siaes.interfaces.vehicle.dto;

import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;

import java.util.UUID;

public record VehicleResponse(
        UUID id,
        String plate,
        String brand,
        String model,
        int year
) {
    public VehicleResponse(VehicleEntity vehicle) {
        this(vehicle.getId(), vehicle.getPlate(), vehicle.getBrand(), vehicle.getModel(), vehicle.getYear());
    }
}