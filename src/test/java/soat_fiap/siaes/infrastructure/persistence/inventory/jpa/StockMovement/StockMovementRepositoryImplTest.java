package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.StockMovement;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.StockMovementEntity;
import soat_fiap.siaes.infrastructure.persistence.inventory.jpa.stockmovement.StockMovementJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.inventory.jpa.stockmovement.StockMovementRepositoryImpl;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockMovementRepositoryImplTest {

        @Mock
        private StockMovementJpaRepository jpa;

        @InjectMocks
        private StockMovementRepositoryImpl repository;

        private StockMovementEntity buildEntity(UUID partId) {
            StockMovementEntity entity = new StockMovementEntity();
            entity.setId(UUID.randomUUID());
            entity.setPartId(partId);
            entity.setQuantity(5);
            entity.setBalanceBefore(10);
            entity.setBalanceAfter(5);
            entity.setUnitPrice(BigDecimal.valueOf(20));
            entity.setTotalValue(BigDecimal.valueOf(100));
            entity.setType(MovementType.SAIDA_OS);
            entity.setCreatedAt(LocalDateTime.now());
            return entity;
        }

        @Test
        void findAll_shouldReturnPagedStockMovements() {
            PaginationRequest request =
                    new PaginationRequest(0, 10, "createdAt", "DESC");

            StockMovementEntity entity = buildEntity(UUID.randomUUID());

            Page<StockMovementEntity> page =
                    new PageImpl<>(List.of(entity), PageRequest.of(0, 10), 1);

            when(jpa.findAll(any(Pageable.class))).thenReturn(page);

            PageResponse<StockMovement> response = repository.findAll(request);

            assertThat(response.content()).hasSize(1);
            assertThat(response.number()).isZero();
            assertThat(response.totalElements()).isEqualTo(1);

            ArgumentCaptor<Pageable> captor =
                    ArgumentCaptor.forClass(Pageable.class);

            verify(jpa).findAll(captor.capture());

            Pageable pageable = captor.getValue();

            assertThat(pageable.getSort().getOrderFor("createdAt"))
                    .extracting(Sort.Order::getDirection)
                    .isEqualTo(Sort.Direction.DESC);
        }

        @Test
        void findByPartId_shouldReturnPagedStockMovements() {
            UUID partId = UUID.randomUUID();
            PaginationRequest request =
                    new PaginationRequest(0, 5, "createdAt", "ASC");

            StockMovementEntity entity = buildEntity(partId);

            Page<StockMovementEntity> page =
                    new PageImpl<>(List.of(entity), PageRequest.of(0, 5), 1);

            when(jpa.findByPartId(eq(partId), any(Pageable.class)))
                    .thenReturn(page);

            PageResponse<StockMovement> response =
                    repository.findByPartId(partId, request);

            assertThat(response.content()).hasSize(1);
            assertThat(response.totalElements()).isEqualTo(1);

            verify(jpa).findByPartId(eq(partId), any(Pageable.class));
        }

        @Test
        void save_shouldMapAndPersistStockMovement() {
            UUID partId = UUID.randomUUID();

            StockMovement movement = new StockMovement(
                    partId,
                    MovementType.ENTRADA,
                    5,
                    10,
                    15,
                    BigDecimal.valueOf(20),
                    null
            );

            StockMovementEntity entity = buildEntity(partId);

            when(jpa.save(any(StockMovementEntity.class)))
                    .thenReturn(entity);

            StockMovement result = repository.save(movement);

            assertThat(result).isNotNull();
            assertThat(result.getQuantity()).isEqualTo(5);

            verify(jpa).save(any(StockMovementEntity.class));
        }
}
