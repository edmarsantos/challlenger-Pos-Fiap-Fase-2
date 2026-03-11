package soat_fiap.siaes.application.useCase.user;

import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;

public class FindByDocumentUseCase {
    private final UserGateway userGateway;

    public FindByDocumentUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public UserDomain execute(String document) {
        return userGateway.findByDocument(document);
    }
}