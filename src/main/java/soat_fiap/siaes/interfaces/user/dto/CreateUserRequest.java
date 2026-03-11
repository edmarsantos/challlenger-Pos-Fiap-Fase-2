package soat_fiap.siaes.interfaces.user.dto;

import jakarta.validation.constraints.NotBlank;
import org.springframework.security.crypto.password.PasswordEncoder;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.shared.validation.Document;

public record CreateUserRequest(
        @NotBlank String name,
        @NotBlank String login,
        @NotBlank String password,
        @Document String document,
        @NotBlank String email
) {
    public UserEntity toModel(PasswordEncoder encoder) {
        return new UserEntity(name, login, encoder.encode(password), RoleEnum.CLIENT, document, email);
    }
}