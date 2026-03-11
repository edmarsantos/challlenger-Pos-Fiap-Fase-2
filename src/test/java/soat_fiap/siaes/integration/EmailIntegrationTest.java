package soat_fiap.siaes.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.infrastructure.events.ServiceOrderAwaitingApprovalEvent;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.infrastructure.persistence.vehicle.entity.VehicleEntity;
import soat_fiap.siaes.infrastructure.persistence.vehicle.repository.VehicleJpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EmailIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public JavaMailSender javaMailSender() {
            return mock(JavaMailSender.class);
        }
    }

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Autowired
    private UserJpaRepository userRepository;

    @Autowired
    private VehicleJpaRepository vehicleRepository;

    @Autowired
    private JavaMailSender mailSender;

    private UserEntity testUser;
    private VehicleEntity testVehicle;

    @BeforeEach
    void setUp() {
        reset(mailSender);

        testUser = new UserEntity(
                "Test User for Email",
                "emailtest",
                "password123",
                RoleEnum.CLIENT,
                "930.488.160-97",
                "emailtest@example.com");
        testUser = userRepository.save(testUser);

        testVehicle = new VehicleEntity(
                "XYZ9876",
                "Test Brand",
                "Test Model",
                2024);
        testVehicle = vehicleRepository.save(testVehicle);
    }

    @Test
    void shouldSendEmailWhenServiceOrderAwaitingApprovalEventIsPublished() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        String token = "integration-test-token-123";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                testVehicle.getId(),
                testUser.getId(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        eventPublisher.publishEvent(event);

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assert
        verify(mailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage sentMessage = messageCaptor.getValue();
        assertNotNull(sentMessage);
        assertArrayEquals(new String[] { "emailtest@example.com" }, sentMessage.getTo());
        assertEquals("OS aguardando aprovação", sentMessage.getSubject());

        String body = sentMessage.getText();
        assertNotNull(body);
        assertTrue(body.contains("Test User for Email"));
        assertTrue(body.contains(orderId.toString()));
        assertTrue(body.contains("aguardando aprovação"));
        assertTrue(body.contains("token=" + token));
    }

    @Test
    void shouldIncludeApprovalLinkInEmailBody() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        String token = "link-test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                testVehicle.getId(),
                testUser.getId(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        eventPublisher.publishEvent(event);

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assert
        verify(mailSender).send(messageCaptor.capture());

        SimpleMailMessage sentMessage = messageCaptor.getValue();
        String body = sentMessage.getText();

        assertTrue(body.contains("/client/service-orders/approval"));
        assertTrue(body.contains("token=" + token));
    }

    @Test
    void shouldNotFailApplicationWhenEmailSendingFails() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        String token = "failure-test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                testVehicle.getId(),
                testUser.getId(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        doThrow(new RuntimeException("SMTP server unavailable"))
                .when(mailSender).send(any(SimpleMailMessage.class));

        assertDoesNotThrow(() -> eventPublisher.publishEvent(event));

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }

    @Test
    void shouldSendEmailToCorrectUserEmail() {
        // Arrange
        UserEntity anotherUser = new UserEntity(
                "Another User",
                "anotheruser",
                "password456",
                RoleEnum.CLIENT,
                "986.467.410-28", // Valid CPF
                "another@example.com");
        anotherUser = userRepository.save(anotherUser);

        UUID orderId = UUID.randomUUID();
        String token = "user-email-test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                testVehicle.getId(),
                anotherUser.getId(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        eventPublisher.publishEvent(event);

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assert
        verify(mailSender).send(messageCaptor.capture());

        SimpleMailMessage sentMessage = messageCaptor.getValue();
        assertArrayEquals(new String[] { "another@example.com" }, sentMessage.getTo());
        assertTrue(sentMessage.getText().contains("Another User"));
    }

    @Test
    void shouldIncludeUserNameInEmailGreeting() {
        // Arrange
        UUID orderId = UUID.randomUUID();
        String token = "greeting-test-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                testVehicle.getId(),
                testUser.getId(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderAwaitingApprovalEvent event = new ServiceOrderAwaitingApprovalEvent(order, token);

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        eventPublisher.publishEvent(event);

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assert
        verify(mailSender).send(messageCaptor.capture());

        SimpleMailMessage sentMessage = messageCaptor.getValue();
        String body = sentMessage.getText();

        assertTrue(body.contains("Olá, " + testUser.getName() + "!"));
    }
}
