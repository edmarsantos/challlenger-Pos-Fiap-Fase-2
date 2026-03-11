package soat_fiap.siaes.infrastructure.gateways.vehicle;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.infrastructure.gateways.vehicle.VehicleMapper;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class VehicleMapperTest {

    @Test
    void shouldConvertEntityToDomain() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity =
                new VehicleEntity(id, "ABC1234", "Toyota", "Corolla", 2022);

        VehicleDomain domain = VehicleMapper.toDomain(entity);

        assertNotNull(domain);
        assertEquals(id, domain.getId());
        assertEquals("ABC1234", domain.getPlate());
        assertEquals("Toyota", domain.getBrand());
        assertEquals("Corolla", domain.getModel());
        assertEquals(2022, domain.getYear());
    }

    @Test
    void shouldReturnNullWhenEntityIsNull() {
        VehicleDomain domain = VehicleMapper.toDomain(null);
        assertNull(domain);
    }

    @Test
    void shouldConvertDomainToEntity() {
        UUID id = UUID.randomUUID();

        VehicleDomain domain =
                new VehicleDomain(id, "ABC1234", "Toyota", "Corolla", 2022);

        VehicleEntity entity = VehicleMapper.toEntity(domain);

        assertNotNull(entity);
        assertEquals(id, entity.getId());
        assertEquals("ABC1234", entity.getPlate());
        assertEquals("Toyota", entity.getBrand());
        assertEquals("Corolla", entity.getModel());
        assertEquals(2022, entity.getYear());
    }

    @Test
    void shouldReturnNullWhenDomainIsNull() {
        VehicleEntity entity = VehicleMapper.toEntity(null);
        assertNull(entity);
    }

    @Test
    void shouldConvertEntityToResponse() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity =
                new VehicleEntity(id, "ABC1234", "Toyota", "Corolla", 2022);

        VehicleResponse response = VehicleMapper.toResponse(entity);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals("ABC1234", response.plate());
        assertEquals("Toyota", response.brand());
        assertEquals("Corolla", response.model());
        assertEquals(2022, response.year());
    }
}
