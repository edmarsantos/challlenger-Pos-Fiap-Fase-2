package soat_fiap.siaes.application.useCase.user;

import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.shared.utils.PageResponse;


public class FindAllUserUseCase {
    private final UserGateway userGateway;

    public FindAllUserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public PageResponse<UserDomain> execute(int page, int size) {
        return userGateway.findAll(page, size);
    }
}
