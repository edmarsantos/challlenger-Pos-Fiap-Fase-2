package soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ServiceLaborJpaRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ServiceLaborJpaRepository repository;

    @Test
    void shouldFindServiceLaborById() {
        ServiceLaborEntity serviceLabor = new ServiceLaborEntity("Description", BigDecimal.TEN);
        serviceLabor = repository.save(serviceLabor);

        Optional<ServiceLaborEntity> found = repository.findById(serviceLabor.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getDescription()).isEqualTo(serviceLabor.getDescription());
    }

    @Test
    void shouldCheckExistsByDescription() {
        ServiceLaborEntity serviceLabor = new ServiceLaborEntity("Unique Description", BigDecimal.TEN);
        repository.save(serviceLabor);

        boolean exists = repository.existsByDescription("Unique Description");

        assertThat(exists).isTrue();
    }
}
