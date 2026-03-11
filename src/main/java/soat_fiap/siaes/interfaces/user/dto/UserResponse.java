package soat_fiap.siaes.interfaces.user.dto;

import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;

public record UserResponse(
    String id,
    String name,
    String login,
    String role,
    String document,
    String email
){
    public UserResponse(UserEntity user) {
        this(user.getId().toString(), user.getName(), user.getLogin(), user.getRole().toString(), user.getDocumentAsString(), user.getEmail());
    }

    public UserResponse(UserDomain user) {
        this(
                user.getId().toString(),
                user.getName(),
                user.getLogin(),
                user.getRole(),
                user.getDocument(),
                user.getEmail()
        );
    }
}