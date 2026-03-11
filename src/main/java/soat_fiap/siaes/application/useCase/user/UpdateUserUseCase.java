package soat_fiap.siaes.application.useCase.user;

import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.interfaces.user.dto.UpdateUserRequest;

import java.util.UUID;

public class UpdateUserUseCase {
    private final UserGateway userGateway;

    public UpdateUserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public UserDomain execute(UUID id, UpdateUserRequest userUpdates) {
        UserDomain existingUser = userGateway.findById(id);
        if (userUpdates.document() != null &&
                userGateway.existsByDocumentAndIdNot(userUpdates.document(), id)) {

            throw new RuntimeException("Documento já está em uso por outro usuário");
        }
        UserDomain updatedUser = new UserDomain(
                existingUser.getId(),
                userUpdates.name() != null ? userUpdates.name() : existingUser.getName(),
                existingUser.getLogin(),
                existingUser.getPassword(),
                existingUser.getEmail(),
                userUpdates.role() != null ? userUpdates.role().getRole() : existingUser.getRole(),
                userUpdates.document() != null ? userUpdates.document() : existingUser.getDocument()
        );

        return userGateway.updateUser(updatedUser);
    }
}
