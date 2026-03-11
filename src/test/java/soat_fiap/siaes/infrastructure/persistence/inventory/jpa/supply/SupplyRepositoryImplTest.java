package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.supply;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SupplyRepositoryImplTest {

    @Mock
    private SupplyJpaRepository supplyJpaRepository;

    @InjectMocks
    private SupplyRepositoryImpl repository;

    private SupplyEntity buildEntity(UUID id, String name) {
        SupplyEntity entity = new SupplyEntity();
        entity.setId(id);
        entity.setName(name);
        entity.setAvailable(true);
        entity.setSupplier("Fornecedor");
        entity.setUnitMeasure(UnitMeasure.UNIT);
        entity.setUnitPrice(BigDecimal.valueOf(50));
        return entity;
    }

    @Test
    void save_shouldMapAndPersistSupply() {
        Supply supply = new Supply(
                "bandeija",
                BigDecimal.valueOf(50),
                UnitMeasure.UNIT,
                "Fornecedor",
                true
        );

        SupplyEntity entity = buildEntity(UUID.randomUUID(), "bandeija");

        when(supplyJpaRepository.save(any(SupplyEntity.class)))
                .thenReturn(entity);

        Supply result = repository.save(supply);

        assertThat(result).isNotNull();
        assertThat(result.getSupplier()).isEqualTo("Fornecedor");

        verify(supplyJpaRepository).save(any(SupplyEntity.class));
    }

    @Test
    void findById_shouldReturnMappedSupply() {
        UUID id = UUID.randomUUID();
        SupplyEntity entity = buildEntity(id, "Óleo");

        when(supplyJpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        Optional<Supply> result = repository.findById(id);

        assertThat(result).isPresent();
        assertThat(result.get().getSupplier()).isEqualTo("Fornecedor");

        verify(supplyJpaRepository).findById(id);
    }

    @Test
    void existsById_shouldDelegateToJpa() {
        UUID id = UUID.randomUUID();

        when(supplyJpaRepository.existsById(id)).thenReturn(true);

        boolean exists = repository.existsById(id);

        assertThat(exists).isTrue();
        verify(supplyJpaRepository).existsById(id);
    }

    @Test
    void deleteById_shouldDelegateToJpa() {
        UUID id = UUID.randomUUID();

        repository.deleteById(id);

        verify(supplyJpaRepository).deleteById(id);
    }

    @Test
    void findAll_withPaginationAndSorting() {
        PaginationRequest request =
                new PaginationRequest(0, 10, "name", "DESC");

        SupplyEntity entity = buildEntity(UUID.randomUUID(), "Óleo Cambio");

        Page<SupplyEntity> page =
                new PageImpl<>(List.of(entity), PageRequest.of(0, 10), 1);

        when(supplyJpaRepository.findAll(any(Pageable.class)))
                .thenReturn(page);

        PageResponse<Supply> response = repository.findAll(request);

        assertThat(response.content()).hasSize(1);
        assertThat(response.number()).isZero();
        assertThat(response.totalElements()).isEqualTo(1);

        ArgumentCaptor<Pageable> captor =
                ArgumentCaptor.forClass(Pageable.class);

        verify(supplyJpaRepository).findAll(captor.capture());

        Pageable pageable = captor.getValue();

        assertThat(pageable.getSort().getOrderFor("name"))
                .extracting(Sort.Order::getDirection)
                .isEqualTo(Sort.Direction.DESC);
    }

    @Test
    void findAll_withoutPagination_shouldReturnAllSupplies() {
        SupplyEntity entity = buildEntity(UUID.randomUUID(), "Lubrificante");

        when(supplyJpaRepository.findAll())
                .thenReturn(List.of(entity));

        List<Supply> result = repository.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getSupplier()).isEqualTo("Fornecedor");

        verify(supplyJpaRepository).findAll();
    }
}
