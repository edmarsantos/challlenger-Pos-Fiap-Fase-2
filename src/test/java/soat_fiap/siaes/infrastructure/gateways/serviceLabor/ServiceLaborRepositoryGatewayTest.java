package soat_fiap.siaes.infrastructure.gateways.serviceLabor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository.ServiceLaborJpaRepository;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServiceLaborRepositoryGatewayTest {

    @Mock
    private ServiceLaborJpaRepository repository;

    @InjectMocks
    private ServiceLaborRepositoryGateway gateway;

    @Test
    void shouldFindAll() {
        ServiceLaborEntity entity = mock(ServiceLaborEntity.class);
        when(entity.getId()).thenReturn(UUID.randomUUID());
        when(entity.getDescription()).thenReturn("Desc");
        when(entity.getLaborCost()).thenReturn(BigDecimal.TEN);

        Page<ServiceLaborEntity> page = new PageImpl<>(List.of(entity));
        when(repository.findAll(any(Pageable.class))).thenReturn(page);

        PageResponse<ServiceLaborResponse> result = gateway.findAll(0, 10);

        assertNotNull(result);
        assertEquals(1, result.content().size());
        verify(repository).findAll(any(Pageable.class));
    }

    @Test
    void shouldFindByIdResponse() {
        UUID id = UUID.randomUUID();
        ServiceLaborEntity entity = mock(ServiceLaborEntity.class);
        when(entity.getId()).thenReturn(id);
        when(entity.getDescription()).thenReturn("Desc");
        when(entity.getLaborCost()).thenReturn(BigDecimal.TEN);

        when(repository.findById(id)).thenReturn(Optional.of(entity));

        ServiceLaborResponse result = gateway.findByIdResponse(id);

        assertNotNull(result);
        assertEquals(id.toString(), result.id());
    }

    @Test
    void shouldPersist() {
        ServiceLaborDomain domain = new ServiceLaborDomain(null, "Desc", BigDecimal.TEN);
        ServiceLaborEntity entity = mock(ServiceLaborEntity.class);
        when(entity.getId()).thenReturn(UUID.randomUUID());
        when(entity.getDescription()).thenReturn("Desc");
        when(entity.getLaborCost()).thenReturn(BigDecimal.TEN);

        when(repository.save(any(ServiceLaborEntity.class))).thenReturn(entity);

        ServiceLaborResponse result = gateway.persist(domain);

        assertNotNull(result);
        assertEquals("Desc", result.description());
        verify(repository).save(any(ServiceLaborEntity.class));
    }

    @Test
    void shouldCheckExistsByDescription() {
        when(repository.existsByDescription("Desc")).thenReturn(true);
        assertTrue(gateway.existsByDescription("Desc"));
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
    void shouldCheckExistsByDescriptionAndIdNot() {
        UUID id = UUID.randomUUID();
        when(repository.existsByDescriptionAndIdNot("Desc", id)).thenReturn(true);
        assertTrue(gateway.existsByDescriptionAndIdNot("Desc", id));
    }
}
