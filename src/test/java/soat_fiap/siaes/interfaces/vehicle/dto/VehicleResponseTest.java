package soat_fiap.siaes.interfaces.vehicle.dto;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleResponseTest {

    @Test
    void shouldCreateResponseFromEntity() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity = new VehicleEntity(
                id,
                "ABC1234",
                "Toyota",
                "Corolla",
                2022
        );

        VehicleResponse response = new VehicleResponse(entity);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals("ABC1234", response.plate());
        assertEquals("Toyota", response.brand());
        assertEquals("Corolla", response.model());
        assertEquals(2022, response.year());
    }
}
