package soat_fiap.siaes.infrastructure.gateways.serviceOrder;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.repository.ServiceOrderJpaRepository;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;

@ExtendWith(MockitoExtension.class)
class ServiceOrderRepositoryGatewayTest {

    @Mock
    private ServiceOrderJpaRepository repository;

    @InjectMocks
    private ServiceOrderRepositoryGateway gateway;

    @Test
    void shouldFindByIdResponse() {
        UUID id = UUID.randomUUID();
        ServiceOrderEntity entity = mock(ServiceOrderEntity.class);
        when(entity.getId()).thenReturn(id);

        var vehicle = mock(soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity.class);
        when(vehicle.getPlate()).thenReturn("ABC1234");
        when(entity.getVehicle()).thenReturn(vehicle);

        var user = mock(soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity.class);
        when(user.getName()).thenReturn("User Name");
        when(entity.getUser()).thenReturn(user);

        when(entity.getOrderActivities()).thenReturn(java.util.Collections.emptyList());

        when(repository.findById(id)).thenReturn(Optional.of(entity));

        ServiceOrderResponse response = gateway.findByIdResponse(id);

        assertNotNull(response);
        assertEquals(id.toString(), response.id());
    }

    @Test
    void shouldThrowExceptionWhenServiceOrderNotFound() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> gateway.findByIdResponse(id));
    }

    @Test
    void shouldFindAll() {
        Page<ServiceOrderEntity> page = new PageImpl<>(Collections.emptyList());
        when(repository.findAll(any(Pageable.class))).thenReturn(page);

        PageResponse<ServiceOrderResponse> result = gateway.findAll(0, 10);

        assertNotNull(result);
        verify(repository).findAll(any(Pageable.class));
    }

    @Test
    void shouldPersistServiceOrder() {
        // Mock Domain input
        ServiceOrderDomain domain = mock(ServiceOrderDomain.class);
        // Mock Entity output from save
        ServiceOrderEntity entity = mock(ServiceOrderEntity.class);
        when(entity.getId()).thenReturn(UUID.randomUUID());

        var vehicle = mock(soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity.class);
        lenient().when(vehicle.getPlate()).thenReturn("ABC1234");
        lenient().when(entity.getVehicle()).thenReturn(vehicle);

        var user = mock(soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity.class);
        lenient().when(user.getName()).thenReturn("User Name");
        lenient().when(entity.getUser()).thenReturn(user);

        lenient().when(entity.getOrderActivities()).thenReturn(java.util.Collections.emptyList());

        when(repository.save(any(ServiceOrderEntity.class))).thenReturn(entity);

        ServiceOrderDomain result = gateway.persist(domain);

        assertNotNull(result);
        verify(repository).save(any(ServiceOrderEntity.class));
    }

    @Test
    void shouldUpdateStatus() {
        ServiceOrderDomain domain = mock(ServiceOrderDomain.class);
        UUID id = UUID.randomUUID();
        when(domain.getId()).thenReturn(id);
        when(domain.getStatus()).thenReturn(soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus.FINALIZADA);

        gateway.updateStatus(domain);

        verify(repository).updateStatus(eq(id),
                eq(soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus.FINALIZADA), any());
    }

    @Test
    void shouldCheckExistsById() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(true);

        assertTrue(gateway.existsById(id));
    }

    @Test
    void shouldDeleteById() {
        UUID id = UUID.randomUUID();
        doNothing().when(repository).deleteById(id);

        gateway.deleteById(id);

        verify(repository).deleteById(id);
    }

    @Test
    void shouldLoadStockItems() {
        UUID id = UUID.randomUUID();
        ServiceOrderEntity entity = mock(ServiceOrderEntity.class);
        soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity activity = mock(
                soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity.class);
        soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity item = mock(
                soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity.class);
        soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity part = mock(
                soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity.class);

        when(part.getId()).thenReturn(UUID.randomUUID());
        when(item.getPartStock()).thenReturn(part);
        when(item.getQuantity()).thenReturn(5);

        when(activity.getOrderItems()).thenReturn(java.util.List.of(item));
        when(entity.getOrderActivities()).thenReturn(java.util.List.of(activity));

        when(repository.findById(id)).thenReturn(Optional.of(entity));

        var result = gateway.loadStockItems(id);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(5, result.get(0).quantity());
    }
}
