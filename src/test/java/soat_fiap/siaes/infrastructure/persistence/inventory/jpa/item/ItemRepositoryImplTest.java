package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.item;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemRepositoryImplTest {

    @Mock
    private ItemJpaRepository jpaRepository;

    @InjectMocks
    private ItemRepositoryImpl repository;

    @Test
    void findById_shouldReturnPartWhenEntityIsPartEntity() {
        UUID id = UUID.randomUUID();

        PartEntity entity = new PartEntity();
        entity.setId(id);
        entity.setName("Filtro");
        entity.setUnitPrice(BigDecimal.TEN);
        entity.setUnitMeasure(UnitMeasure.UNIT);

        when(jpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        Optional<Item> result = repository.findById(id);

        assertThat(result).isPresent();
        assertThat(result.get()).isInstanceOf(Part.class);
    }

    @Test
    void findById_shouldReturnSupplyWhenEntityIsSupplyEntity() {
        UUID id = UUID.randomUUID();

        SupplyEntity entity = new SupplyEntity();
        entity.setId(id);
        entity.setName("Óleo");
        entity.setUnitPrice(BigDecimal.valueOf(20));
        entity.setUnitMeasure(UnitMeasure.LT);
        entity.setAvailable(true);

        when(jpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        Optional<Item> result = repository.findById(id);

        assertThat(result).isPresent();
        assertThat(result.get()).isInstanceOf(Supply.class);
    }

    @Test
    void save_shouldPersistAndReturnPart() {
        Part part = new Part(
                "Filtro",
                BigDecimal.valueOf(30),
                UnitMeasure.UNIT,
                10,
                0,
                "EAN123",
                "Bosch",
                5
        );

        PartEntity entity = new PartEntity();
        entity.setId(UUID.randomUUID());

        when(jpaRepository.save(any()))
                .thenReturn(entity);

        Item saved = repository.save(part);

        assertThat(saved).isInstanceOf(Part.class);
        verify(jpaRepository).save(any());
    }

    @Test
    void save_shouldPersistAndReturnSupply() {
        Supply supply = new Supply(
                "Diesel",
                BigDecimal.valueOf(50),
                UnitMeasure.LT,
                "Shell",
                true
        );

        SupplyEntity entity = new SupplyEntity();
        entity.setId(UUID.randomUUID());

        when(jpaRepository.save(any()))
                .thenReturn(entity);

        Item saved = repository.save(supply);

        assertThat(saved).isInstanceOf(Supply.class);
        verify(jpaRepository).save(any());
    }

    @Test
    void findAll_shouldReturnMixedItems() {
        PartEntity part = new PartEntity();
        part.setId(UUID.randomUUID());

        SupplyEntity supply = new SupplyEntity();
        supply.setId(UUID.randomUUID());
        supply.setAvailable(true);

        when(jpaRepository.findAll())
                .thenReturn(List.of(part, supply));

        List<Item> result = repository.findAll();

        assertThat(result)
                .hasSize(2)
                .anyMatch(Part.class::isInstance)
                .anyMatch(Supply.class::isInstance);
    }

    @Test
    void existsById_shouldDelegateToJpa() {
        UUID id = UUID.randomUUID();

        when(jpaRepository.existsById(id))
                .thenReturn(true);

        boolean exists = repository.existsById(id);

        assertThat(exists).isTrue();
        verify(jpaRepository).existsById(id);
    }
}
