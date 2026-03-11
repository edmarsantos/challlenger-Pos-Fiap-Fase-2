package soat_fiap.siaes.infrastructure.persistence.vehicle.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class VehicleJpaRepositoryTest {

    @Autowired
    private VehicleJpaRepository repository;

    private VehicleEntity createVehicle(String plate) {
        return new VehicleEntity(
                plate,
                "Toyota",
                "Corolla",
                2022
        );
    }

    @Test
    void shouldSaveAndFindById() {
        VehicleEntity saved = repository.save(createVehicle("ABC-1234"));

        Optional<VehicleEntity> found = repository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("ABC1234", found.get().getPlate());
    }

    @Test
    void shouldCheckExistsByPlate() {
        repository.save(createVehicle("DEF-5678"));

        assertTrue(repository.existsByPlate("DEF5678"));
        assertFalse(repository.existsByPlate("XXX9999"));
    }

    @Test
    void shouldCheckExistsById() {
        VehicleEntity saved = repository.save(createVehicle("GHI-0001"));

        assertTrue(repository.existsById(saved.getId()));
    }

    @Test
    void shouldCheckExistsByPlateAndIdNot() {
        VehicleEntity saved = repository.save(createVehicle("JKL-2222"));

        UUID otherId = UUID.randomUUID();

        assertTrue(repository.existsByPlateAndIdNot("JKL2222", otherId));
        assertFalse(repository.existsByPlateAndIdNot("JKL2222", saved.getId()));
    }

    @Test
    void shouldFindByPlateIgnoreCase() {
        repository.save(createVehicle("mno-3333"));

        Optional<VehicleEntity> found =
                repository.findByPlateIgnoreCase("MNO3333");

        assertTrue(found.isPresent());
        assertEquals("MNO3333", found.get().getPlate());
    }

    @Test
    void shouldFindAllPaged() {
        repository.save(createVehicle("AAA-1111"));
        repository.save(createVehicle("BBB-2222"));

        Page<VehicleEntity> page =
                repository.findAll(PageRequest.of(0, 1));

        assertEquals(1, page.getContent().size());
        assertEquals(2, page.getTotalElements());
    }

    @Test
    void shouldDeleteById() {
        VehicleEntity saved = repository.save(createVehicle("CCC-3333"));

        repository.deleteById(saved.getId());

        assertFalse(repository.existsById(saved.getId()));
    }
}
