package soat_fiap.siaes.infrastructure.persistence.orderItem.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class OrderItemJpaRepositoryTest {

    @Autowired
    private OrderItemJpaRepository repository;

    @Test
    void shouldFindAllByOrderActivityId() {
        List<OrderItemEntity> result = repository.findAllByOrderActivityId(UUID.randomUUID());
        assertNotNull(result);
    }
}
