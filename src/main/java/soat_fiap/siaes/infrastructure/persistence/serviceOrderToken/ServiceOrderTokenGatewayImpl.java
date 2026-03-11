package soat_fiap.siaes.infrastructure.persistence.serviceOrderToken;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ServiceOrderTokenGatewayImpl implements ServiceOrderTokenGateway {

    private final ServiceOrderTokenRepository repository;

    @Override
    public Optional<ServiceOrderToken> findByToken(String token) {
        return repository.findByToken(token)
                .map(this::toDomain);
    }

    @Override
    public ServiceOrderToken save(ServiceOrderToken token) {
        var saved = repository.save(toEntity(token));
        return toDomain(saved);
    }

    @Override
    public void delete(ServiceOrderToken token) {
        if (token == null || token.getId() == null) return;
        repository.deleteById(token.getId());
    }

    private ServiceOrderTokenEntity toEntity(ServiceOrderToken domain) {
        return ServiceOrderTokenEntity.builder()
                .id(domain.getId())
                .token(domain.getToken())
                .serviceOrderId(domain.getServiceOrderId())
                .expiration(domain.getExpiration())
                .build();
    }

    private ServiceOrderToken toDomain(ServiceOrderTokenEntity entity) {
        return new ServiceOrderToken(
                entity.getId(),
                entity.getToken(),
                entity.getServiceOrderId(),
                entity.getExpiration()
        );
    }
}
