package soat_fiap.siaes.infrastructure.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository.ServiceLaborJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.infrastructure.persistence.vehicle.repository.VehicleJpaRepository;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
@Profile("!test")
public class InitialSystemConfig implements CommandLineRunner {

    private final UserJpaRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ServiceLaborJpaRepository serviceLaborRepository;
    private final VehicleJpaRepository vehicleRepository;
    private final PartGateway partRepository;

    @Override
    @Transactional
    public void run(String... args) {

        // Usuários
        createUserIfNotExist("admin", "Administrator", "admin", RoleEnum.ADMIN, "239.413.650-29", "admin@email.com");
        createUserIfNotExist("collaborator", "Collaborator da silva", "collaborator", RoleEnum.COLLABORATOR, "27.295.338/0001-74", "collaborator@email.com");
        createUserIfNotExist("client", "Cliente da silva", "123", RoleEnum.CLIENT, "986.467.410-28", "client@email.com");
        createUserIfNotExist("admin2", "admin2", "123", RoleEnum.ADMIN, "532.294.820-18", "vinelouzada@gmail.com");

        // Serviços
        createServiceLaborIfNotExist("Troca de Óleo", new BigDecimal("120.00"));
        createServiceLaborIfNotExist("Alinhamento e Balanceamento", new BigDecimal("180.00"));
        createServiceLaborIfNotExist("Substituição de Pastilhas de Freio", new BigDecimal("250.00"));

        // Veículos
        createVehicleIfNotExist("ABC1234", "Toyota", "Corolla", 2020);
        createVehicleIfNotExist("DEF5678", "Volkswagen", "Golf", 2019);
        createVehicleIfNotExist("GHI9012", "Honda", "CR-V", 2021);

        // Insumos
        createPartStockIfNotExist("7891234567890", "Filtro de Óleo Motor", 120, 20, BigDecimal.valueOf(35.0));
        createPartStockIfNotExist("7899876543210", "Velas de Ignição", 80, 15, BigDecimal.valueOf(12.5));
        createPartStockIfNotExist("7894561237890", "Pastilhas de Freio Dianteira", 50, 10, BigDecimal.valueOf(95.0));
    }

    private void createUserIfNotExist(
            String login,
            String name,
            String password,
            RoleEnum role,
            String document,
            String email
    ) {
        if (userRepository.findByLogin(login).isPresent()) {
            return;
        }

        userRepository.save(
                new UserEntity(
                        name,
                        login,
                        passwordEncoder.encode(password),
                        role,
                        document,
                        email
                )
        );
    }

    private void createVehicleIfNotExist(
            String plate,
            String brand,
            String model,
            Integer year
    ) {
        if (vehicleRepository.findByPlateIgnoreCase(plate).isPresent()) {
            return;
        }

        vehicleRepository.save(
                new VehicleEntity(plate, brand, model, year)
        );
    }

    private void createServiceLaborIfNotExist(
            String description,
            BigDecimal laborCost
    ) {
        if (serviceLaborRepository.findByDescription(description).isPresent()) {
            return;
        }

        serviceLaborRepository.save(
                new ServiceLaborEntity(description, laborCost)
        );
    }

    private void createPartStockIfNotExist(
            String ean,
            String name,
            Integer stockQuantity,
            Integer minimumStock,
            BigDecimal unitPrice
    ) {
        if (partRepository.findByEan(ean).isPresent()) {
            return;
        }

        partRepository.save(
                new Part(
                        name,
                        unitPrice,
                        UnitMeasure.UNIT,
                        stockQuantity,
                        0,
                        ean,
                        "teste",
                        minimumStock
                )
        );
    }
}
