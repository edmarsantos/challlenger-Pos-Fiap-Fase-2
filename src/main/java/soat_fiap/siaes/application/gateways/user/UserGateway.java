package soat_fiap.siaes.application.gateways.user;

import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

public interface UserGateway {
    UserDomain createUser(UserDomain user);
    UserDomain updateUser(UserDomain user);
    void deleteById(UUID id);
    UserDomain findById(UUID id);
    PageResponse<UserDomain> findAll(int page, int size);
    UserDomain findByDocument(String document);
    boolean existsByDocumentAndIdNot(String document, UUID id);
    boolean existsByLoginOrDocument(String login, String document);
}