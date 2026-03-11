package soat_fiap.siaes.infrastructure.gateways.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.infrastructure.gateways.vehicle.VehicleRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.infrastructure.persistence.vehicle.repository.VehicleJpaRepository;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleRepositoryGatewayTest {

    @Mock
    private VehicleJpaRepository repository;

    @InjectMocks
    private VehicleRepositoryGateway gateway;

    @Test
    void shouldPersistVehicle() {
        UUID id = UUID.randomUUID();

        VehicleDomain domain =
                new VehicleDomain(id, "ABC1234", "Toyota", "Corolla", 2022);

        VehicleEntity entity =
                new VehicleEntity(id, "ABC1234", "Toyota", "Corolla", 2022);

        when(repository.save(any(VehicleEntity.class))).thenReturn(entity);

        VehicleResponse response = gateway.persist(domain);

        assertNotNull(response);
        assertEquals(id, response.id());
        verify(repository).save(any(VehicleEntity.class));
    }

    @Test
    void shouldCheckExistsByPlate() {
        when(repository.existsByPlate("ABC1234")).thenReturn(true);

        assertTrue(gateway.existsByPlate("ABC1234"));
    }

    @Test
    void shouldCheckExistsById() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(true);

        assertTrue(gateway.existsById(id));
    }

    @Test
    void shouldCheckExistsByPlateAndIdNot() {
        UUID id = UUID.randomUUID();
        when(repository.existsByPlateAndIdNot("ABC1234", id)).thenReturn(true);

        assertTrue(gateway.existsByPlateAndIdNot("ABC1234", id));
    }

    @Test
    void shouldDeleteById() {
        UUID id = UUID.randomUUID();

        assertDoesNotThrow(() -> gateway.deleteById(id));

        verify(repository).deleteById(id);
    }

    @Test
    void shouldFindByIdResponse() {
        UUID id = UUID.randomUUID();

        VehicleEntity entity =
                new VehicleEntity(id, "ABC1234", "Toyota", "Corolla", 2022);

        when(repository.findById(id)).thenReturn(Optional.of(entity));

        VehicleResponse response = gateway.findByIdResponse(id);

        assertEquals(id, response.id());
    }

    @Test
    void shouldFindAllPaged() {
        VehicleEntity entity =
                new VehicleEntity(UUID.randomUUID(), "ABC1234", "Toyota", "Corolla", 2022);

        Page<VehicleEntity> page =
                new PageImpl<>(List.of(entity), PageRequest.of(0, 10), 1);

        when(repository.findAll(any(PageRequest.class))).thenReturn(page);

        PageResponse<VehicleResponse> response = gateway.findAll(0, 10);

        assertEquals(1, response.content().size());
        assertEquals(1, response.totalElements());
    }

    @Test
    void shouldFindByPlate() {
        VehicleEntity entity =
                new VehicleEntity(UUID.randomUUID(), "ABC1234", "Toyota", "Corolla", 2022);

        when(repository.findByPlateIgnoreCase("ABC1234"))
                .thenReturn(Optional.of(entity));

        VehicleResponse response = gateway.findByPlate("ABC1234");

        assertEquals("ABC1234", response.plate());
    }

    @Test
    void shouldThrowExceptionWhenPlateNotFound() {
        when(repository.findByPlateIgnoreCase("XXX9999"))
                .thenReturn(Optional.empty());

        RuntimeException exception =
                assertThrows(RuntimeException.class,
                        () -> gateway.findByPlate("XXX9999"));

        assertTrue(exception.getMessage().contains("Veiculo não encontrado by placa"));
    }

    @Test
    void shouldThrowExceptionWhenIdNotFound() {
        UUID id = UUID.randomUUID();

        when(repository.findById(id)).thenReturn(Optional.empty());

        RuntimeException exception =
                assertThrows(RuntimeException.class,
                        () -> gateway.findByIdResponse(id));

        assertEquals("Veiculo não encontrado", exception.getMessage());
    }

}
