package soat_fiap.siaes.infrastructure.gateways.email;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SmtpEmailSenderTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private SmtpEmailSender smtpEmailSender;

    @Test
    void shouldSendEmailSuccessfully() {
        // Arrange
        String to = "test@example.com";
        String subject = "Test Subject";
        String body = "Test Body";

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        smtpEmailSender.send(to, subject, body);

        // Assert
        verify(mailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage capturedMessage = messageCaptor.getValue();
        assertNotNull(capturedMessage);
        assertArrayEquals(new String[] { to }, capturedMessage.getTo());
        assertEquals(subject, capturedMessage.getSubject());
        assertEquals(body, capturedMessage.getText());
    }

    @Test
    void shouldSendEmailWithMultilineBody() {
        // Arrange
        String to = "user@example.com";
        String subject = "Multi-line Test";
        String body = "Line 1\nLine 2\nLine 3";

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        smtpEmailSender.send(to, subject, body);

        // Assert
        verify(mailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage capturedMessage = messageCaptor.getValue();
        assertEquals(body, capturedMessage.getText());
    }

    @Test
    void shouldSendEmailWithSpecialCharacters() {
        // Arrange
        String to = "special@example.com";
        String subject = "Título com acentuação";
        String body = "Corpo com caracteres especiais: áéíóú ñ ç";

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        smtpEmailSender.send(to, subject, body);

        // Assert
        verify(mailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage capturedMessage = messageCaptor.getValue();
        assertEquals(subject, capturedMessage.getSubject());
        assertEquals(body, capturedMessage.getText());
    }

    @Test
    void shouldPropagateExceptionWhenMailSenderFails() {
        // Arrange
        String to = "fail@example.com";
        String subject = "Fail Test";
        String body = "This should fail";

        doThrow(new RuntimeException("Mail server error"))
                .when(mailSender).send(any(SimpleMailMessage.class));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> smtpEmailSender.send(to, subject, body));
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }

    @Test
    void shouldHandleEmptySubject() {
        // Arrange
        String to = "test@example.com";
        String subject = "";
        String body = "Body without subject";

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        smtpEmailSender.send(to, subject, body);

        // Assert
        verify(mailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage capturedMessage = messageCaptor.getValue();
        assertEquals("", capturedMessage.getSubject());
    }

    @Test
    void shouldHandleEmptyBody() {
        // Arrange
        String to = "test@example.com";
        String subject = "Subject without body";
        String body = "";

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);

        // Act
        smtpEmailSender.send(to, subject, body);

        // Assert
        verify(mailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage capturedMessage = messageCaptor.getValue();
        assertEquals("", capturedMessage.getText());
    }
}
