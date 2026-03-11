package soat_fiap.siaes.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;
import soat_fiap.siaes.infrastructure.persistence.serviceOrderToken.ServiceOrderTokenRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ServiceOrderTokenIntegrationTest {

    @Autowired
    private ServiceOrderTokenGateway tokenGateway;

    @Autowired
    private ServiceOrderTokenRepository tokenRepository;

    @BeforeEach
    void setUp() {
        tokenRepository.deleteAll();
    }

    @Test
    void shouldSaveAndFindTokenByTokenString() {
        UUID orderId = UUID.randomUUID();
        String tokenString = "integration-test-token-" + UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken token = new ServiceOrderToken(
                null,
                tokenString,
                orderId,
                expiration);

        ServiceOrderToken savedToken = tokenGateway.save(token);

        assertNotNull(savedToken);
        assertNotNull(savedToken.getId());
        assertEquals(tokenString, savedToken.getToken());
        assertEquals(orderId, savedToken.getServiceOrderId());

        Optional<ServiceOrderToken> foundToken = tokenGateway.findByToken(tokenString);

        assertTrue(foundToken.isPresent());
        assertEquals(savedToken.getId(), foundToken.get().getId());
        assertEquals(tokenString, foundToken.get().getToken());
        assertEquals(orderId, foundToken.get().getServiceOrderId());
    }

    @Test
    void shouldReturnEmptyWhenTokenNotFound() {
        String nonExistentToken = "non-existent-token-" + UUID.randomUUID();

        Optional<ServiceOrderToken> result = tokenGateway.findByToken(nonExistentToken);

        assertFalse(result.isPresent());
    }

    @Test
    void shouldPersistTokenExpiration() {
        UUID orderId = UUID.randomUUID();
        String tokenString = "expiration-test-token-" + UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(3);

        ServiceOrderToken token = new ServiceOrderToken(
                null,
                tokenString,
                orderId,
                expiration);

        tokenGateway.save(token);

        Optional<ServiceOrderToken> foundToken = tokenGateway.findByToken(tokenString);

        assertTrue(foundToken.isPresent());
        assertNotNull(foundToken.get().getExpiration());
        assertTrue(foundToken.get().getExpiration().isAfter(LocalDateTime.now()));
        assertTrue(foundToken.get().getExpiration().isBefore(LocalDateTime.now().plusDays(4)));
    }

    @Test
    void shouldDeleteToken() {
        UUID orderId = UUID.randomUUID();
        String tokenString = "delete-test-token-" + UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(1);

        ServiceOrderToken token = new ServiceOrderToken(
                null,
                tokenString,
                orderId,
                expiration);

        ServiceOrderToken savedToken = tokenGateway.save(token);
        assertNotNull(savedToken.getId());

        Optional<ServiceOrderToken> foundBeforeDelete = tokenGateway.findByToken(tokenString);
        assertTrue(foundBeforeDelete.isPresent());

        tokenGateway.delete(savedToken);

        Optional<ServiceOrderToken> foundAfterDelete = tokenGateway.findByToken(tokenString);
        assertFalse(foundAfterDelete.isPresent());
    }

    @Test
    void shouldHandleMultipleTokensForDifferentOrders() {
        UUID orderId1 = UUID.randomUUID();
        UUID orderId2 = UUID.randomUUID();
        String token1 = "multi-token-1-" + UUID.randomUUID();
        String token2 = "multi-token-2-" + UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken serviceToken1 = new ServiceOrderToken(null, token1, orderId1, expiration);
        ServiceOrderToken serviceToken2 = new ServiceOrderToken(null, token2, orderId2, expiration);

        tokenGateway.save(serviceToken1);
        tokenGateway.save(serviceToken2);

        Optional<ServiceOrderToken> found1 = tokenGateway.findByToken(token1);
        Optional<ServiceOrderToken> found2 = tokenGateway.findByToken(token2);

        assertTrue(found1.isPresent());
        assertTrue(found2.isPresent());
        assertEquals(orderId1, found1.get().getServiceOrderId());
        assertEquals(orderId2, found2.get().getServiceOrderId());
        assertNotEquals(found1.get().getId(), found2.get().getId());
    }

    @Test
    void shouldPersistAllTokenFields() {
        UUID orderId = UUID.randomUUID();
        String tokenString = "full-fields-token-" + UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.of(2026, 12, 31, 23, 59, 59);

        ServiceOrderToken token = new ServiceOrderToken(
                null,
                tokenString,
                orderId,
                expiration);

        ServiceOrderToken savedToken = tokenGateway.save(token);

        Optional<ServiceOrderToken> foundToken = tokenGateway.findByToken(tokenString);

        assertTrue(foundToken.isPresent());
        ServiceOrderToken retrieved = foundToken.get();

        assertNotNull(retrieved.getId());
        assertEquals(tokenString, retrieved.getToken());
        assertEquals(orderId, retrieved.getServiceOrderId());
        assertEquals(expiration.getYear(), retrieved.getExpiration().getYear());
        assertEquals(expiration.getMonth(), retrieved.getExpiration().getMonth());
        assertEquals(expiration.getDayOfMonth(), retrieved.getExpiration().getDayOfMonth());
    }
}
