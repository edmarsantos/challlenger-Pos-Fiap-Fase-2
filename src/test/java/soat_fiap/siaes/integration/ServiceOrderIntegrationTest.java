package soat_fiap.siaes.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.vehicle.repository.VehicleJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;


import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class ServiceOrderIntegrationTest {

        @Autowired
        private ServiceOrderGateway gateway;

        @Autowired
        private UserJpaRepository userRepository;

        @Autowired
        private VehicleJpaRepository vehicleRepository;


        @Test
        void shouldPersistAndFindServiceOrder() {
                // 1. Create User
                // Constructor: name, login, password, role, document, email
                UserEntity user = new UserEntity(
                                "Test User",
                                "testuser",
                                "password",
                                RoleEnum.CLIENT,
                                "930.488.160-97",
                                "test@test.com");
                userRepository.save(user);

                // 2. Create Vehicle
                // Constructor: plate, brand, model, year
                VehicleEntity vehicle = new VehicleEntity(
                                "ABC1234",
                                "Brand",
                                "Model",
                                2023);
                vehicleRepository.save(vehicle);

                // 3. Create Service Order
                ServiceOrderDomain domain = new ServiceOrderDomain(
                                user.getId(),
                                vehicle.getId(),
                                ServiceOrderStatus.RECEBIDA);

                ServiceOrderDomain saved = gateway.persist(domain);
                assertNotNull(saved.getId());

                ServiceOrderResponse found = gateway.findByIdResponse(saved.getId());
                assertNotNull(found);
        }
}
