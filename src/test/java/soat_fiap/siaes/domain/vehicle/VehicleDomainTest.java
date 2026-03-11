package soat_fiap.siaes.domain.vehicle;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.time.Year;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class VehicleDomainTest {

    @Test
    void shouldCreateVehicleWithFullConstructor() {
        UUID id = UUID.randomUUID();

        VehicleDomain vehicle = new VehicleDomain(
                id,
                "abc-1234",
                "Toyota",
                "Corolla",
                2022
        );

        assertEquals(id, vehicle.getId());
        assertEquals("ABC1234", vehicle.getPlate());
        assertEquals("Toyota", vehicle.getBrand());
        assertEquals("Corolla", vehicle.getModel());
        assertEquals(2022, vehicle.getYear());
    }

    @Test
    void shouldCreateVehicleWithSimplifiedConstructor() {
        VehicleDomain vehicle = new VehicleDomain(
                "def-5678",
                "Honda",
                "Civic",
                2021
        );

        assertNotNull(vehicle.getId());
        assertEquals("DEF5678", vehicle.getPlate());
    }

    @Test
    void shouldRestoreVehicle() {
        UUID id = UUID.randomUUID();

        VehicleDomain vehicle = VehicleDomain.restore(
                id,
                "ghi-9999",
                "Ford",
                "Focus",
                2020
        );

        assertEquals(id, vehicle.getId());
        assertEquals("GHI9999", vehicle.getPlate());
    }

    @Test
    void shouldFormatPlateCorrectly() {
        VehicleDomain vehicle = new VehicleDomain(
                "abc-1234",
                "VW",
                "Golf",
                2019
        );

        assertEquals("ABC1234", vehicle.getPlate());
    }

    @Test
    void shouldUpdateVehicleData() {
        VehicleDomain vehicle = new VehicleDomain(
                "abc-1234",
                "Toyota",
                "Corolla",
                2020
        );

        vehicle.updateData(
                "xyz-0001",
                "Chevrolet",
                "Onix",
                2021
        );

        assertEquals("XYZ0001", vehicle.getPlate());
        assertEquals("Chevrolet", vehicle.getBrand());
        assertEquals("Onix", vehicle.getModel());
        assertEquals(2021, vehicle.getYear());
    }

    // Testes de erro

    @Test
    void shouldThrowExceptionWhenPlateIsNull() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () ->
                        new VehicleDomain(
                                UUID.randomUUID(),
                                null,
                                "Fiat",
                                "Uno",
                                2018
                        )
                );

        assertEquals("Placa não pode ser nula", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenYearIsInvalid() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () ->
                        new VehicleDomain(
                                "abc-1234",
                                "Fiat",
                                "Uno",
                                0
                        )
                );

        assertEquals("Ano do veículo inválido", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenYearIsGreaterThanAllowed() {
        int invalidYear = Year.now().getValue() + 2;

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () ->
                        new VehicleDomain(
                                "abc-1234",
                                "Fiat",
                                "Uno",
                                invalidYear
                        )
                );

        assertEquals("Ano do veículo inválido", exception.getMessage());
    }
}
