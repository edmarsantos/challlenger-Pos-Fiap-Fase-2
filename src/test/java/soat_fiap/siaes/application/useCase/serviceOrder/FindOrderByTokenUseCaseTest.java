package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindOrderByTokenUseCaseTest {

    @Mock
    private ServiceOrderTokenGateway tokenGateway;

    @Mock
    private ServiceOrderGateway serviceOrderGateway;

    @InjectMocks
    private FindOrderByTokenUseCase useCase;

    @Test
    void shouldFindServiceOrderByValidToken() {
        String token = "valid-token-123";
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();

        ServiceOrderToken orderToken = new ServiceOrderToken(
                UUID.randomUUID(),
                token,
                orderId,
                LocalDateTime.now().plusDays(1));

        ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                orderId.toString(),
                "ABC1234",
                "Test User",
                LocalDateTime.now(),
                null,
                0L,
                "AGUARDANDO_APROVACAO",
                List.of());

        when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
        when(serviceOrderGateway.findByIdResponse(orderId)).thenReturn(expectedResponse);

        ServiceOrderResponse result = useCase.execute(token);

        assertNotNull(result);
        assertEquals(orderId.toString(), result.id());
        assertEquals("AGUARDANDO_APROVACAO", result.orderStatus());
        verify(tokenGateway).findByToken(token);
        verify(serviceOrderGateway).findByIdResponse(orderId);
    }

    @Test
    void shouldThrowExceptionWhenTokenIsInvalid() {
        String invalidToken = "invalid-token";

        when(tokenGateway.findByToken(invalidToken)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.execute(invalidToken));

        assertEquals("Token inválido", exception.getMessage());
        verify(tokenGateway).findByToken(invalidToken);
        verify(serviceOrderGateway, never()).findByIdResponse(any());
    }

    @Test
    void shouldThrowExceptionWhenTokenIsExpired() {
        String token = "expired-token";
        UUID orderId = UUID.randomUUID();

        ServiceOrderToken expiredToken = new ServiceOrderToken(
                UUID.randomUUID(),
                token,
                orderId,
                LocalDateTime.now().minusDays(1) // Expired
        );

        when(tokenGateway.findByToken(token)).thenReturn(Optional.of(expiredToken));

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> useCase.execute(token));

        assertEquals("Token expirado", exception.getMessage());
        verify(tokenGateway).findByToken(token);
        verify(serviceOrderGateway, never()).findByIdResponse(any());
    }

    @Test
    void shouldValidateTokenExpirationAtExactTime() {
        String token = "exact-time-token";
        UUID orderId = UUID.randomUUID();

        LocalDateTime expirationTime = LocalDateTime.now().minusSeconds(1);
        ServiceOrderToken orderToken = new ServiceOrderToken(
                UUID.randomUUID(),
                token,
                orderId,
                expirationTime);

        when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> useCase.execute(token));

        assertEquals("Token expirado", exception.getMessage());
    }

    @Test
    void shouldAcceptTokenThatIsNotYetExpired() {
        String token = "future-token";
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();

        ServiceOrderToken orderToken = new ServiceOrderToken(
                UUID.randomUUID(),
                token,
                orderId,
                LocalDateTime.now().plusMinutes(1) // Expires in 1 minute
        );

        ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                orderId.toString(),
                "ABC1234",
                "Test User",
                LocalDateTime.now(),
                null,
                0L,
                "AGUARDANDO_APROVACAO",
                List.of());

        when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
        when(serviceOrderGateway.findByIdResponse(orderId)).thenReturn(expectedResponse);

        ServiceOrderResponse result = useCase.execute(token);

        assertNotNull(result);
        verify(serviceOrderGateway).findByIdResponse(orderId);
    }

    @Test
    void shouldCallGatewaysInCorrectOrder() {
        String token = "order-test-token";
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();

        ServiceOrderToken orderToken = new ServiceOrderToken(
                UUID.randomUUID(),
                token,
                orderId,
                LocalDateTime.now().plusDays(1));

        ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                orderId.toString(),
                "ABC1234",
                "Test User",
                LocalDateTime.now(),
                null,
                0L,
                "AGUARDANDO_APROVACAO",
                List.of());

        when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
        when(serviceOrderGateway.findByIdResponse(orderId)).thenReturn(expectedResponse);

        useCase.execute(token);

        var inOrder = inOrder(tokenGateway, serviceOrderGateway);
        inOrder.verify(tokenGateway).findByToken(token);
        inOrder.verify(serviceOrderGateway).findByIdResponse(orderId);
    }
}
