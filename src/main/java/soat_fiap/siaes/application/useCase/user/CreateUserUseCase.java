package soat_fiap.siaes.application.useCase.user;

import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;

public class CreateUserUseCase {
    private final UserGateway userGateway;

    public CreateUserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public UserDomain execute(UserDomain user) {
        if(userGateway.existsByLoginOrDocument(user.getLogin(), user.getDocument())){
            throw new RuntimeException("Login ou Documento já está em uso por outro usuário");
        }
        return userGateway.createUser(user);
    }
}