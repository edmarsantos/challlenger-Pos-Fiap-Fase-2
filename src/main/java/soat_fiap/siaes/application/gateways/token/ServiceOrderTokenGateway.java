package soat_fiap.siaes.application.gateways.token;

import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;

import java.util.Optional;

/**
 * CAMADA: Application (Port)
 * Abstrai a persistência de tokens para os Use Cases.
 * Não depende de Spring/JPA.
 */
public interface ServiceOrderTokenGateway {

    Optional<ServiceOrderToken> findByToken(String token);

    ServiceOrderToken save(ServiceOrderToken token);

    void delete(ServiceOrderToken token);
}
