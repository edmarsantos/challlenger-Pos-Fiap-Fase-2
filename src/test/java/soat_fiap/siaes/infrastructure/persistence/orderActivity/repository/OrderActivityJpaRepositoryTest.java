package soat_fiap.siaes.infrastructure.persistence.orderActivity.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class OrderActivityJpaRepositoryTest {

    @Autowired
    private OrderActivityJpaRepository repository;

    @Test
    void shouldFindByServiceOrderId() {
        List<OrderActivityEntity> result = repository.findByServiceOrderId(UUID.randomUUID());
        assertNotNull(result);
    }
}
