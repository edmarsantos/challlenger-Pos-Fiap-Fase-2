package soat_fiap.siaes.infrastructure.persistence.serviceOrderToken;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServiceOrderTokenGatewayImplTest {

    @Mock
    private ServiceOrderTokenRepository repository;

    @InjectMocks
    private ServiceOrderTokenGatewayImpl gateway;

    @Test
    void shouldFindTokenByTokenString() {
        String tokenString = "test-token-123";
        UUID tokenId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(1);

        ServiceOrderTokenEntity entity = ServiceOrderTokenEntity.builder()
                .id(tokenId)
                .token(tokenString)
                .serviceOrderId(orderId)
                .expiration(expiration)
                .build();

        when(repository.findByToken(tokenString)).thenReturn(Optional.of(entity));

        Optional<ServiceOrderToken> result = gateway.findByToken(tokenString);

        assertTrue(result.isPresent());
        assertEquals(tokenId, result.get().getId());
        assertEquals(tokenString, result.get().getToken());
        assertEquals(orderId, result.get().getServiceOrderId());
        assertEquals(expiration, result.get().getExpiration());
        verify(repository).findByToken(tokenString);
    }

    @Test
    void shouldReturnEmptyWhenTokenNotFound() {
        String tokenString = "non-existent-token";

        when(repository.findByToken(tokenString)).thenReturn(Optional.empty());

        Optional<ServiceOrderToken> result = gateway.findByToken(tokenString);

        assertFalse(result.isPresent());
        verify(repository).findByToken(tokenString);
    }

    @Test
    void shouldSaveToken() {
        UUID tokenId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();
        String tokenString = "save-token-test";
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken domain = new ServiceOrderToken(
                tokenId,
                tokenString,
                orderId,
                expiration);

        ServiceOrderTokenEntity savedEntity = ServiceOrderTokenEntity.builder()
                .id(tokenId)
                .token(tokenString)
                .serviceOrderId(orderId)
                .expiration(expiration)
                .build();

        when(repository.save(any(ServiceOrderTokenEntity.class))).thenReturn(savedEntity);

        ServiceOrderToken result = gateway.save(domain);

        assertNotNull(result);
        assertEquals(tokenId, result.getId());
        assertEquals(tokenString, result.getToken());
        assertEquals(orderId, result.getServiceOrderId());
        assertEquals(expiration, result.getExpiration());
        verify(repository).save(any(ServiceOrderTokenEntity.class));
    }

    @Test
    void shouldDeleteToken() {
        UUID tokenId = UUID.randomUUID();
        String tokenString = "delete-token-test";
        UUID orderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(1);

        ServiceOrderToken domain = new ServiceOrderToken(
                tokenId,
                tokenString,
                orderId,
                expiration);

        gateway.delete(domain);

        verify(repository).deleteById(tokenId);
    }

    @Test
    void shouldNotDeleteWhenTokenIsNull() {
        gateway.delete(null);

        verify(repository, never()).deleteById(any());
    }

    @Test
    void shouldNotDeleteWhenTokenIdIsNull() {
        ServiceOrderToken domain = new ServiceOrderToken(
                null,
                "token",
                UUID.randomUUID(),
                LocalDateTime.now().plusDays(1));

        gateway.delete(domain);

        verify(repository, never()).deleteById(any());
    }

    @Test
    void shouldMapEntityToDomainCorrectly() {
        UUID tokenId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();
        String tokenString = "mapping-test";
        LocalDateTime expiration = LocalDateTime.now().plusDays(3);

        ServiceOrderTokenEntity entity = ServiceOrderTokenEntity.builder()
                .id(tokenId)
                .token(tokenString)
                .serviceOrderId(orderId)
                .expiration(expiration)
                .build();

        when(repository.findByToken(tokenString)).thenReturn(Optional.of(entity));

        Optional<ServiceOrderToken> result = gateway.findByToken(tokenString);

        assertTrue(result.isPresent());
        ServiceOrderToken domain = result.get();
        assertEquals(tokenId, domain.getId());
        assertEquals(tokenString, domain.getToken());
        assertEquals(orderId, domain.getServiceOrderId());
        assertEquals(expiration, domain.getExpiration());
    }

    @Test
    void shouldMapDomainToEntityCorrectly() {
        UUID tokenId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();
        String tokenString = "domain-to-entity-test";
        LocalDateTime expiration = LocalDateTime.now().plusDays(5);

        ServiceOrderToken domain = new ServiceOrderToken(
                tokenId,
                tokenString,
                orderId,
                expiration);

        ServiceOrderTokenEntity savedEntity = ServiceOrderTokenEntity.builder()
                .id(tokenId)
                .token(tokenString)
                .serviceOrderId(orderId)
                .expiration(expiration)
                .build();

        when(repository.save(any(ServiceOrderTokenEntity.class))).thenReturn(savedEntity);

        gateway.save(domain);

        verify(repository).save(argThat(entity -> entity.getId().equals(tokenId) &&
                entity.getToken().equals(tokenString) &&
                entity.getServiceOrderId().equals(orderId) &&
                entity.getExpiration().equals(expiration)));
    }
}
