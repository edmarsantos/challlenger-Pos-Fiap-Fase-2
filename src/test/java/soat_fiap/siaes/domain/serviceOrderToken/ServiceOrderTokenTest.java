package soat_fiap.siaes.domain.serviceOrderToken;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ServiceOrderTokenTest {

    @Test
    void shouldCreateValidServiceOrderToken() {
        UUID id = UUID.randomUUID();
        String token = "valid-token-123";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, token, serviceOrderId, expiration);

        assertNotNull(serviceOrderToken);
        assertEquals(id, serviceOrderToken.getId());
        assertEquals(token, serviceOrderToken.getToken());
        assertEquals(serviceOrderId, serviceOrderToken.getServiceOrderId());
        assertEquals(expiration, serviceOrderToken.getExpiration());
    }

    @Test
    void shouldThrowExceptionWhenTokenIsNull() {
        UUID id = UUID.randomUUID();
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new ServiceOrderToken(id, null, serviceOrderId, expiration));

        assertEquals("Token não deve ser vazio", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTokenIsEmpty() {
        UUID id = UUID.randomUUID();
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new ServiceOrderToken(id, "", serviceOrderId, expiration));

        assertEquals("Token não deve ser vazio", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTokenIsBlank() {
        UUID id = UUID.randomUUID();
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new ServiceOrderToken(id, "   ", serviceOrderId, expiration));

        assertEquals("Token não deve ser vazio", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenServiceOrderIdIsNull() {
        UUID id = UUID.randomUUID();
        String token = "valid-token";
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new ServiceOrderToken(id, token, null, expiration));

        assertEquals("serviceOrderId não deve ser nulo", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenExpirationIsNull() {
        UUID id = UUID.randomUUID();
        String token = "valid-token";
        UUID serviceOrderId = UUID.randomUUID();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new ServiceOrderToken(id, token, serviceOrderId, null));

        assertEquals("expiration não deve ser nula", exception.getMessage());
    }

    @Test
    void shouldAllowNullId() {
        String token = "valid-token";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(null, token, serviceOrderId, expiration);

        assertNotNull(serviceOrderToken);
        assertNull(serviceOrderToken.getId());
        assertEquals(token, serviceOrderToken.getToken());
    }

    @Test
    void shouldReturnTrueWhenTokenIsExpired() {
        UUID id = UUID.randomUUID();
        String token = "expired-token";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().minusDays(1);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, token, serviceOrderId, expiration);

        assertTrue(serviceOrderToken.isExpired(LocalDateTime.now()));
    }

    @Test
    void shouldReturnFalseWhenTokenIsNotExpired() {
        UUID id = UUID.randomUUID();
        String token = "valid-token";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, token, serviceOrderId, expiration);

        assertFalse(serviceOrderToken.isExpired(LocalDateTime.now()));
    }

    @Test
    void shouldReturnTrueWhenNowIsExactlyAfterExpiration() {
        UUID id = UUID.randomUUID();
        String token = "exact-expiration-token";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.of(2026, 1, 1, 12, 0, 0);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, token, serviceOrderId, expiration);

        LocalDateTime oneSecondAfter = LocalDateTime.of(2026, 1, 1, 12, 0, 1);
        assertTrue(serviceOrderToken.isExpired(oneSecondAfter));
    }

    @Test
    void shouldReturnFalseWhenNowIsExactlyBeforeExpiration() {
        UUID id = UUID.randomUUID();
        String token = "before-expiration-token";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.of(2026, 1, 1, 12, 0, 0);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, token, serviceOrderId, expiration);

        LocalDateTime oneSecondBefore = LocalDateTime.of(2026, 1, 1, 11, 59, 59);
        assertFalse(serviceOrderToken.isExpired(oneSecondBefore));
    }

    @Test
    void shouldReturnFalseWhenNowIsExactlyAtExpiration() {
        UUID id = UUID.randomUUID();
        String token = "at-expiration-token";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.of(2026, 1, 1, 12, 0, 0);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, token, serviceOrderId, expiration);

        assertFalse(serviceOrderToken.isExpired(expiration));
    }

    @Test
    void shouldAcceptLongTokenString() {
        UUID id = UUID.randomUUID();
        String longToken = "a".repeat(500);
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, longToken, serviceOrderId, expiration);

        assertEquals(longToken, serviceOrderToken.getToken());
    }

    @Test
    void shouldAcceptSpecialCharactersInToken() {
        UUID id = UUID.randomUUID();
        String specialToken = "token-with-special!@#$%^&*()_+-=[]{}|;:',.<>?/~`";
        UUID serviceOrderId = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        ServiceOrderToken serviceOrderToken = new ServiceOrderToken(id, specialToken, serviceOrderId, expiration);

        assertEquals(specialToken, serviceOrderToken.getToken());
    }
}
