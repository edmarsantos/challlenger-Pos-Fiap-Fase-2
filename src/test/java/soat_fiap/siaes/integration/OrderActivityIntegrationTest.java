package soat_fiap.siaes.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository.ServiceLaborJpaRepository;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class OrderActivityIntegrationTest {

    @Autowired
    private OrderActivityGateway gateway;

    @Autowired
    private ServiceLaborJpaRepository serviceLaborRepository;

    @Autowired
    private ServiceOrderGateway serviceOrderGateway;


    @Test
    void shouldPersistAndFindOrderActivity() {
        var serviceLabor = new ServiceLaborEntity(
                "Description " + UUID.randomUUID(), java.math.BigDecimal.TEN);
        serviceLaborRepository.save(serviceLabor);

        var serviceOrder = new ServiceOrderDomain(
                UUID.randomUUID(),
                UUID.randomUUID(),
                ServiceOrderStatus.RECEBIDA);
        var savedOrder = serviceOrderGateway.persist(serviceOrder);

        OrderActivityDomain domain = new OrderActivityDomain(
                savedOrder.getId(),
                serviceLabor.getId());

        OrderActivityDomain saved = gateway.persist(domain);
        assertNotNull(saved.getId());

        OrderActivityResponse found = gateway.findByIdResponse(saved.getId());
        assertNotNull(found);
    }
}
