package soat_fiap.siaes.domain.serviceOrderToken;


import java.time.LocalDateTime;
import java.util.UUID;

/**
 * CAMADA: Domain
 * Token de aprovação da Ordem de Serviço.
 * Sem JPA/Spring.
 */
public class ServiceOrderToken {

    private final UUID id;
    private final String token;
    private final UUID serviceOrderId;
    private final LocalDateTime expiration;

    public ServiceOrderToken(UUID id, String token, UUID serviceOrderId, LocalDateTime expiration) {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("Token não deve ser vazio");
        }
        if (serviceOrderId == null) {
            throw new IllegalArgumentException("serviceOrderId não deve ser nulo");
        }
        if (expiration == null) {
            throw new IllegalArgumentException("expiration não deve ser nula");
        }

        this.id = id;
        this.token = token;
        this.serviceOrderId = serviceOrderId;
        this.expiration = expiration;
    }

    public UUID getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public UUID getServiceOrderId() {
        return serviceOrderId;
    }

    public LocalDateTime getExpiration() {
        return expiration;
    }

    public boolean isExpired(LocalDateTime now) {
        return now.isAfter(expiration);
    }
}

