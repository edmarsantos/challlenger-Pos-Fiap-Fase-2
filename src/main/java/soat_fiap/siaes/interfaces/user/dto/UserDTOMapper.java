package soat_fiap.siaes.interfaces.user.dto;

import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;

public class UserDTOMapper {
    public UserResponse toResponse(UserDomain user) {
        return new UserResponse(
                user.getId().toString(),
                user.getName(),
                user.getLogin(),
                user.getRole(),
                user.getDocument(),
                user.getEmail()
        );
    }

    public UserDomain toUser(CreateUserRequest request) {
        return new UserDomain(
                null,
                request.name(),
                request.login(),
                request.password(),
                request.email(),
                RoleEnum.CLIENT.getRole(),
                request.document()
        );
    }
}