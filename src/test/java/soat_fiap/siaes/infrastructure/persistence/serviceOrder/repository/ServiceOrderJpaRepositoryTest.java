package soat_fiap.siaes.infrastructure.persistence.serviceOrder.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class ServiceOrderJpaRepositoryTest {

    @Autowired
    private ServiceOrderJpaRepository repository;

    @Test
    void shouldFindByUserId() {
        Page<ServiceOrderEntity> result = repository.findByUserId(UUID.randomUUID(), PageRequest.of(0, 10));
        assertNotNull(result);
    }
}
