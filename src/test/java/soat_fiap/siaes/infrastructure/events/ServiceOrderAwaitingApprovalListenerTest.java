package soat_fiap.siaes.infrastructure.events;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.email.EmailSender;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.domain.user.UserDomain;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServiceOrderAwaitingApprovalListenerTest {

    @Mock
    private EmailSender emailSender;

    @Mock
    private ApprovalLinkBuilder approvalLinkBuilder;

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private ServiceOrderAwaitingApprovalListener listener;

    @Test
    void shouldSendEmailWhenEventIsReceived() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token-123";
        String approvalLink = "http://localhost:8080/client/service-orders/approval?token=" + token;

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        UserDomain user = new UserDomain(
                userId, "João Silva", "joao", "password",
                "joao@example.com", "CLIENT", "12345678909");

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenReturn(user);
        when(approvalLinkBuilder.build(orderId, token)).thenReturn(approvalLink);

        // Act
        listener.onAwaitingApproval(event);

        // Assert
        verify(userGateway, times(1)).findById(userId);
        verify(approvalLinkBuilder, times(1)).build(orderId, token);
        verify(emailSender, times(1)).send(eq("joao@example.com"), anyString(), anyString());
    }

    @Test
    void shouldSendEmailWithCorrectSubject() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        UserDomain user = new UserDomain(
                userId, "Maria Santos", "maria", "password",
                "maria@example.com", "CLIENT", "98765432100");

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenReturn(user);
        when(approvalLinkBuilder.build(orderId, token)).thenReturn("http://link.com");

        ArgumentCaptor<String> subjectCaptor = ArgumentCaptor.forClass(String.class);

        // Act
        listener.onAwaitingApproval(event);

        // Assert
        verify(emailSender).send(anyString(), subjectCaptor.capture(), anyString());
        assertEquals("OS aguardando aprovação", subjectCaptor.getValue());
    }

    @Test
    void shouldSendEmailWithCorrectBody() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token";
        String approvalLink = "http://localhost:8080/approval?token=" + token;

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        UserDomain user = new UserDomain(
                userId, "Pedro Oliveira", "pedro", "password",
                "pedro@example.com", "CLIENT", "11122233344");

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenReturn(user);
        when(approvalLinkBuilder.build(orderId, token)).thenReturn(approvalLink);

        ArgumentCaptor<String> bodyCaptor = ArgumentCaptor.forClass(String.class);

        // Act
        listener.onAwaitingApproval(event);

        // Assert
        verify(emailSender).send(anyString(), anyString(), bodyCaptor.capture());
        String body = bodyCaptor.getValue();

        assertTrue(body.contains("Olá, Pedro Oliveira!"));
        assertTrue(body.contains("OS #" + orderId));
        assertTrue(body.contains(approvalLink));
        assertTrue(body.contains("aguardando aprovação"));
    }

    @Test
    void shouldNotPropagateExceptionWhenEmailSenderFails() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        UserDomain user = new UserDomain(
                userId, "Ana Costa", "ana", "password",
                "ana@example.com", "CLIENT", "55566677788");

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenReturn(user);
        when(approvalLinkBuilder.build(orderId, token)).thenReturn("http://link.com");
        doThrow(new RuntimeException("Email service unavailable"))
                .when(emailSender).send(anyString(), anyString(), anyString());

        // Act & Assert - should not throw exception
        assertDoesNotThrow(() -> listener.onAwaitingApproval(event));
        verify(emailSender, times(1)).send(anyString(), anyString(), anyString());
    }

    @Test
    void shouldNotPropagateExceptionWhenUserGatewayFails() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenThrow(new RuntimeException("User not found"));

        // Act & Assert - should not throw exception
        assertDoesNotThrow(() -> listener.onAwaitingApproval(event));
        verify(userGateway, times(1)).findById(userId);
        verify(emailSender, never()).send(anyString(), anyString(), anyString());
    }

    @Test
    void shouldNotPropagateExceptionWhenApprovalLinkBuilderFails() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        UserDomain user = new UserDomain(
                userId, "Carlos Mendes", "carlos", "password",
                "carlos@example.com", "CLIENT", "99988877766");

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenReturn(user);
        when(approvalLinkBuilder.build(orderId, token)).thenThrow(new RuntimeException("Link builder error"));

        // Act & Assert - should not throw exception
        assertDoesNotThrow(() -> listener.onAwaitingApproval(event));
        verify(approvalLinkBuilder, times(1)).build(orderId, token);
        verify(emailSender, never()).send(anyString(), anyString(), anyString());
    }

    @Test
    void shouldCallDependenciesInCorrectOrder() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        UserDomain user = new UserDomain(
                userId, "Lucia Ferreira", "lucia", "password",
                "lucia@example.com", "CLIENT", "44455566677");

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        when(userGateway.findById(userId)).thenReturn(user);
        when(approvalLinkBuilder.build(orderId, token)).thenReturn("http://link.com");

        // Act
        listener.onAwaitingApproval(event);

        // Assert - verify order of invocations
        var inOrder = inOrder(userGateway, approvalLinkBuilder, emailSender);
        inOrder.verify(userGateway).findById(userId);
        inOrder.verify(approvalLinkBuilder).build(orderId, token);
        inOrder.verify(emailSender).send(anyString(), anyString(), anyString());
    }
}
