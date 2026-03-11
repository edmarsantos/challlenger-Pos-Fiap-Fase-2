package soat_fiap.siaes.infrastructure.gateways.serviceLabor;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ServiceLaborMapperTest {

    @Test
    void shouldMapEntityToDomain() {
        UUID id = UUID.randomUUID();
        ServiceLaborEntity entity = new ServiceLaborEntity(id, "Troca de Óleo", new BigDecimal("100.00"));

        ServiceLaborDomain domain = ServiceLaborMapper.toDomain(entity);

        assertThat(domain).isNotNull();
        assertThat(domain.getId()).isEqualTo(id);
        assertThat(domain.getDescription()).isEqualTo("Troca de Óleo");
        assertThat(domain.getLaborCost()).isEqualTo(new BigDecimal("100.00"));
    }

    @Test
    void shouldMapDomainToEntity() {
        UUID id = UUID.randomUUID();
        ServiceLaborDomain domain = new ServiceLaborDomain(id, "Pintura", new BigDecimal("500.00"));

        ServiceLaborEntity entity = ServiceLaborMapper.toEntity(domain);

        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(id);
        assertThat(entity.getDescription()).isEqualTo("Pintura");
        assertThat(entity.getLaborCost()).isEqualTo(new BigDecimal("500.00"));
    }

    @Test
    void shouldMapEntityToResponse() {
        UUID id = UUID.randomUUID();
        ServiceLaborEntity entity = new ServiceLaborEntity(id, "Balanceamento", new BigDecimal("80.00"));

        ServiceLaborResponse response = ServiceLaborMapper.toResponse(entity);

        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(id.toString());
        assertThat(response.description()).isEqualTo("Balanceamento");
        assertThat(response.laborCost()).isEqualTo(new BigDecimal("80.00"));
    }

    @Test
    void shouldReturnNullWhenInputIsNull() {
        assertThat(ServiceLaborMapper.toDomain(null)).isNull();
        assertThat(ServiceLaborMapper.toEntity(null)).isNull();
        assertThat(ServiceLaborMapper.toResponse(null)).isNull();
    }
}
