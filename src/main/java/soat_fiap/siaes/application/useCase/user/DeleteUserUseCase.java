package soat_fiap.siaes.application.useCase.user;


import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;

import java.util.UUID;

public class DeleteUserUseCase {
    private final UserGateway userGateway;

    public DeleteUserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public void execute(UUID id) {
        UserDomain userDomain = this.userGateway.findById(id);
        userGateway.deleteById(userDomain.getId());
    }
}
