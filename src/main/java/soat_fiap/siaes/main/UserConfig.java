package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.application.useCase.user.*;
import soat_fiap.siaes.infrastructure.gateways.user.UserMapper;
import soat_fiap.siaes.infrastructure.gateways.user.UserRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.interfaces.user.dto.UserDTOMapper;

@Configuration
public class UserConfig {
    @Bean
    CreateUserUseCase createUserCase(UserGateway userGateway) {
        return new CreateUserUseCase(userGateway);
    }

    @Bean
    UpdateUserUseCase updateUserCase(UserGateway userGateway) {
        return new UpdateUserUseCase(userGateway);
    }

    @Bean
    FindAllUserUseCase findAllUserCase(UserGateway userGateway) {
        return new FindAllUserUseCase(userGateway);
    }

    @Bean
    DeleteUserUseCase deleteUserUserCase(UserGateway userGateway) {
        return new DeleteUserUseCase(userGateway);
    }

    @Bean
    FindByDocumentUseCase findByDocumentUserCase(UserGateway userGateway) {
        return new FindByDocumentUseCase(userGateway);
    }

    @Bean
    UserGateway userGateway(UserJpaRepository userRepository, PasswordEncoder encoder) {
        return new UserRepositoryGateway(userRepository, encoder);
    }

    @Bean
    UserMapper userEntityMapper() {
        return new UserMapper();
    }

    @Bean
    UserDTOMapper userDTOMapper() {
        return new UserDTOMapper();
    }
}
