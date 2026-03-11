package soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ServiceLaborEntityTest {

    @Test
    void shouldCreateEntityWithFullConstructor() {
        UUID id = UUID.randomUUID();
        String description = "Troca de Óleo";
        BigDecimal laborCost = new BigDecimal("150.00");

        ServiceLaborEntity entity = new ServiceLaborEntity(id, description, laborCost);

        assertThat(entity.getId()).isEqualTo(id);
        assertThat(entity.getDescription()).isEqualTo(description);
        assertThat(entity.getLaborCost()).isEqualTo(laborCost);
        assertThat(entity.getIdAsString()).isEqualTo(id.toString());
    }

    @Test
    void shouldCreateEntityWithoutIdConstructor() {
        String description = "Alinhamento";
        BigDecimal laborCost = new BigDecimal("200.00");

        ServiceLaborEntity entity = new ServiceLaborEntity(description, laborCost);

        assertThat(entity.getId()).isNull();
        assertThat(entity.getDescription()).isEqualTo(description);
        assertThat(entity.getLaborCost()).isEqualTo(laborCost);
    }

    @Test
    void shouldCreateReferencedEntity() {
        UUID id = UUID.randomUUID();

        ServiceLaborEntity entity = ServiceLaborEntity.referente(id);

        assertThat(entity.getId()).isEqualTo(id);
        assertThat(entity.getDescription()).isNull();
        assertThat(entity.getLaborCost()).isNull();
    }

    @Test
    void shouldSettersWorkCorrectly() {
        ServiceLaborEntity entity = new ServiceLaborEntity("Desc", BigDecimal.TEN);

        entity.setDescription("New Desc");
        entity.setLaborCost(new BigDecimal("50.00"));

        assertThat(entity.getDescription()).isEqualTo("New Desc");
        assertThat(entity.getLaborCost()).isEqualTo(new BigDecimal("50.00"));
    }
}
