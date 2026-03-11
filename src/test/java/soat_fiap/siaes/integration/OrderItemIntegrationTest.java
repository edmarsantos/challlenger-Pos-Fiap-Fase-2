package soat_fiap.siaes.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.infrastructure.persistence.inventory.jpa.part.PartJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository.ServiceLaborJpaRepository;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class OrderItemIntegrationTest {

    @Autowired
    private OrderItemGateway gateway;

    @Autowired
    private PartJpaRepository partRepository;

    @Autowired
    private ServiceLaborJpaRepository serviceLaborRepository;

    @Autowired
    private ServiceOrderGateway serviceOrderGateway;

    @Autowired
    private OrderActivityGateway orderActivityGateway;

    @Test
    void shouldPersistAndFindOrderItem() {
        // 1. Service Labor
        var serviceLabor = new soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity(
                "Description " + UUID.randomUUID(), java.math.BigDecimal.TEN);
        serviceLaborRepository.save(serviceLabor);

        // 2. Service Order
        var serviceOrder = new soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain(
                UUID.randomUUID(),
                UUID.randomUUID(),
                soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus.RECEBIDA);
        var savedOrder = serviceOrderGateway.persist(serviceOrder);

        // 3. Order Activity
        var activityDomain = new soat_fiap.siaes.domain.orderActivity.OrderActivityDomain(
                savedOrder.getId(),
                serviceLabor.getId());
        var savedActivity = orderActivityGateway.persist(activityDomain);

        // 4. Part (Stock Item)
        var part = new PartEntity();
        part.setName("Part Name " + UUID.randomUUID());
        part.setUnitPrice(BigDecimal.TEN);
        part.setUnitMeasure(UnitMeasure.UNIT); // Assuming UNIT is correct, will verify
        part.setQuantity(100);
        part.setReservedQuantity(0);
        part.setEan("12345678" + UUID.randomUUID().toString().substring(0, 5));
        part.setManufacturer("Manufacturer");
        part.setMinimumStockQuantity(5);
        partRepository.save(part);

        // 5. Order Item
        OrderItemDomain domain = new OrderItemDomain(
                part.getId(),
                savedActivity.getId(),
                10,
                BigDecimal.TEN);

        OrderItemResponse saved = gateway.persist(domain);
        assertNotNull(saved.id());

        OrderItemResponse found = gateway.findByIdResponse(saved.id());
        assertNotNull(found);
    }
}
