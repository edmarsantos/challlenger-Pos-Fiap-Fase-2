package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApproveOrRejectByTokenUseCaseTest {

        @Mock
        private ServiceOrderGateway serviceOrderGateway;

        @Mock
        private ServiceOrderTokenGateway tokenGateway;

        @InjectMocks
        private ApproveOrRejectByTokenUseCase useCase;

        @Test
        void shouldApproveServiceOrderSuccessfully() {
                String token = "valid-token-123";
                UUID orderId = UUID.randomUUID();
                UUID userId = UUID.randomUUID();
                UUID vehicleId = UUID.randomUUID();

                ServiceOrderToken orderToken = new ServiceOrderToken(
                                UUID.randomUUID(),
                                token,
                                orderId,
                                LocalDateTime.now().plusDays(1));

                ServiceOrderDomain order = new ServiceOrderDomain(
                                orderId, vehicleId, userId,
                                LocalDateTime.now(), null,
                                ServiceOrderStatus.AGUARDANDO_APROVACAO);

                ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                                orderId.toString(), "ABC1234", "Test User",
                                LocalDateTime.now(), null, 0L, "APROVADO_CLIENTE", List.of());

                when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
                when(serviceOrderGateway.findByIdDomain(orderId)).thenReturn(order);
                when(serviceOrderGateway.findByIdResponseForce(orderId)).thenReturn(expectedResponse);

                ServiceOrderResponse result = useCase.execute(token, ServiceOrderStatus.APROVADO_CLIENTE);

                assertNotNull(result);
                assertEquals("APROVADO_CLIENTE", result.orderStatus());
                verify(tokenGateway).findByToken(token);
                verify(serviceOrderGateway).findByIdDomain(orderId);
                verify(serviceOrderGateway).updateStatus(order);
                verify(tokenGateway).delete(orderToken);
        }

        @Test
        void shouldRejectServiceOrderSuccessfully() {
                String token = "valid-token-456";
                UUID orderId = UUID.randomUUID();
                UUID userId = UUID.randomUUID();
                UUID vehicleId = UUID.randomUUID();

                ServiceOrderToken orderToken = new ServiceOrderToken(
                                UUID.randomUUID(),
                                token,
                                orderId,
                                LocalDateTime.now().plusDays(1));

                ServiceOrderDomain order = new ServiceOrderDomain(
                                orderId, vehicleId, userId,
                                LocalDateTime.now(), null,
                                ServiceOrderStatus.AGUARDANDO_APROVACAO);

                ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                                orderId.toString(), "ABC1234", "Test User",
                                LocalDateTime.now(), null, 0L, "REPROVADO_CLIENTE", List.of());
                when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
                when(serviceOrderGateway.findByIdDomain(orderId)).thenReturn(order);
                when(serviceOrderGateway.findByIdResponseForce(orderId)).thenReturn(expectedResponse);

                ServiceOrderResponse result = useCase.execute(token, ServiceOrderStatus.REPROVADO_CLIENTE);

                assertNotNull(result);
                assertEquals("REPROVADO_CLIENTE", result.orderStatus());
                verify(tokenGateway).delete(orderToken);
        }

        @Test
        void shouldThrowExceptionWhenTokenIsInvalid() {
                String invalidToken = "invalid-token";

                when(tokenGateway.findByToken(invalidToken)).thenReturn(Optional.empty());

                IllegalArgumentException exception = assertThrows(
                                IllegalArgumentException.class,
                                () -> useCase.execute(invalidToken, ServiceOrderStatus.APROVADO_CLIENTE));

                assertEquals("Token inválido", exception.getMessage());
                verify(tokenGateway).findByToken(invalidToken);
                verify(serviceOrderGateway, never()).findByIdDomain(any());
                verify(tokenGateway, never()).delete(any());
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
                                () -> useCase.execute(token, ServiceOrderStatus.APROVADO_CLIENTE));

                assertEquals("Token expirado", exception.getMessage());
                verify(tokenGateway).findByToken(token);
                verify(serviceOrderGateway, never()).findByIdDomain(any());
                verify(tokenGateway, never()).delete(any());
        }

        @Test
        void shouldThrowExceptionWhenOrderStatusIsNotAwaitingApproval() {
                String token = "valid-token";
                UUID orderId = UUID.randomUUID();
                UUID userId = UUID.randomUUID();
                UUID vehicleId = UUID.randomUUID();

                ServiceOrderToken orderToken = new ServiceOrderToken(
                                UUID.randomUUID(),
                                token,
                                orderId,
                                LocalDateTime.now().plusDays(1));

                ServiceOrderDomain order = new ServiceOrderDomain(
                                orderId, vehicleId, userId,
                                LocalDateTime.now(), null,
                                ServiceOrderStatus.EM_EXECUCAO // Wrong status
                );

                when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
                when(serviceOrderGateway.findByIdDomain(orderId)).thenReturn(order);

                IllegalStateException exception = assertThrows(
                                IllegalStateException.class,
                                () -> useCase.execute(token, ServiceOrderStatus.APROVADO_CLIENTE));

                assertEquals("Status inválido", exception.getMessage());
                verify(serviceOrderGateway, never()).updateStatus(any());
                verify(tokenGateway, never()).delete(any());
        }

        @Test
        void shouldThrowExceptionWhenNewStatusIsInvalid() {
                String token = "valid-token";
                UUID orderId = UUID.randomUUID();
                UUID userId = UUID.randomUUID();
                UUID vehicleId = UUID.randomUUID();

                ServiceOrderToken orderToken = new ServiceOrderToken(
                                UUID.randomUUID(),
                                token,
                                orderId,
                                LocalDateTime.now().plusDays(1));

                ServiceOrderDomain order = new ServiceOrderDomain(
                                orderId, vehicleId, userId,
                                LocalDateTime.now(), null,
                                ServiceOrderStatus.AGUARDANDO_APROVACAO);

                when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
                when(serviceOrderGateway.findByIdDomain(orderId)).thenReturn(order);

                IllegalArgumentException exception = assertThrows(
                                IllegalArgumentException.class,
                                () -> useCase.execute(token, ServiceOrderStatus.EM_EXECUCAO) // Invalid status for token
                                                                                             // approval
                );

                assertEquals("Novo status inválido para aprovação por token", exception.getMessage());
                verify(serviceOrderGateway, never()).updateStatus(any());
                verify(tokenGateway, never()).delete(any());
        }

        @Test
        void shouldDeleteTokenAfterSuccessfulApproval() {
                String token = "valid-token";
                UUID orderId = UUID.randomUUID();
                UUID userId = UUID.randomUUID();
                UUID vehicleId = UUID.randomUUID();

                ServiceOrderToken orderToken = new ServiceOrderToken(
                                UUID.randomUUID(),
                                token,
                                orderId,
                                LocalDateTime.now().plusDays(1));

                ServiceOrderDomain order = new ServiceOrderDomain(
                                orderId, vehicleId, userId,
                                LocalDateTime.now(), null,
                                ServiceOrderStatus.AGUARDANDO_APROVACAO);

                ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                                orderId.toString(), "ABC1234", "Test User",
                                LocalDateTime.now(), null, 0L, "APROVADO_CLIENTE", List.of());

                when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
                when(serviceOrderGateway.findByIdDomain(orderId)).thenReturn(order);
                when(serviceOrderGateway.findByIdResponseForce(orderId)).thenReturn(expectedResponse);

                useCase.execute(token, ServiceOrderStatus.APROVADO_CLIENTE);

                verify(tokenGateway, times(1)).delete(orderToken);
        }

        @Test
        void shouldUpdateOrderStatusBeforeDeletingToken() {
                String token = "valid-token";
                UUID orderId = UUID.randomUUID();
                UUID userId = UUID.randomUUID();
                UUID vehicleId = UUID.randomUUID();

                ServiceOrderToken orderToken = new ServiceOrderToken(
                                UUID.randomUUID(),
                                token,
                                orderId,
                                LocalDateTime.now().plusDays(1));

                ServiceOrderDomain order = new ServiceOrderDomain(
                                orderId, vehicleId, userId,
                                LocalDateTime.now(), null,
                                ServiceOrderStatus.AGUARDANDO_APROVACAO);

                ServiceOrderResponse expectedResponse = new ServiceOrderResponse(
                                orderId.toString(), "ABC1234", "Test User",
                                LocalDateTime.now(), null, 0L, "APROVADO_CLIENTE", List.of());

                when(tokenGateway.findByToken(token)).thenReturn(Optional.of(orderToken));
                when(serviceOrderGateway.findByIdDomain(orderId)).thenReturn(order);
                when(serviceOrderGateway.findByIdResponseForce(orderId)).thenReturn(expectedResponse);

                useCase.execute(token, ServiceOrderStatus.APROVADO_CLIENTE);

                var inOrder = inOrder(serviceOrderGateway, tokenGateway);
                inOrder.verify(serviceOrderGateway).updateStatus(order);
                inOrder.verify(tokenGateway).delete(orderToken);
        }
}
