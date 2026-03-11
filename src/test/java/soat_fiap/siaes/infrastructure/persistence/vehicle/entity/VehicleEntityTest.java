package soat_fiap.siaes.infrastructure.persistence.vehicle.entity;

import org.junit.jupiter.api.Test;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class VehicleEntityTest {

    @Test
    void shouldCreateEntityWithFullConstructor() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity = new VehicleEntity(
                id,
                "abc-1234",
                "Toyota",
                "Corolla",
                2022
        );

        assertEquals(id, entity.getId());
        assertEquals("abc-1234", entity.getPlate());
        assertEquals("Toyota", entity.getBrand());
        assertEquals("Corolla", entity.getModel());
        assertEquals(2022, entity.getYear());
    }

    @Test
    void shouldCreateEntityWithoutIdAndFormatPlate() {
        VehicleEntity entity = new VehicleEntity(
                "abc-1234",
                "Honda",
                "Civic",
                2021
        );

        assertNull(entity.getId());
        assertEquals("ABC1234", entity.getPlate());
        assertEquals("Honda", entity.getBrand());
        assertEquals("Civic", entity.getModel());
        assertEquals(2021, entity.getYear());
    }

    @Test
    void shouldCreateEntityWithOnlyId() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity = new VehicleEntity(id);

        assertEquals(id, entity.getId());
    }

    @Test
    void shouldFormatPlate() {
        VehicleEntity entity = new VehicleEntity("abc-1234", "VW", "Golf", 2020);

        assertEquals("ABC1234", entity.getPlate());
    }

    @Test
    void shouldThrowExceptionWhenPlateIsNull() {
        VehicleEntity entity = new VehicleEntity("abc-1234", "Fiat", "Uno", 2019);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> entity.setPlate(null));

        assertEquals("Placa não pode ser nula", exception.getMessage());
    }

    @Test
    void shouldReturnIdAsString() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity = new VehicleEntity(id);

        assertEquals(id.toString(), entity.getIdAsString());
    }
}
