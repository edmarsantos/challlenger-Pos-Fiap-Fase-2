package soat_fiap.siaes.application.useCase.helper;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.gateways.user.UserMapper;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;


@Component
public class HelperUseCase {

    private final UserJpaRepository userRepository;

    public HelperUseCase(UserJpaRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity carregarUsuarioEximioJWT() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Usuário não autenticado.");
        }

        String username = authentication.getName();

        return userRepository.findByLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
    }

    public RoleEnum getRoleUsuarioLogado() {
        return carregarUsuarioEximioJWT().getRole();
    }

    public UserDomain carregarUsuarioEximioJWTDomain() {
        return UserMapper.toDomainObj(this.carregarUsuarioEximioJWT());
    }
}