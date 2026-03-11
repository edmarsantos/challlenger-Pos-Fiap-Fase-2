package soat_fiap.siaes.application.gateways.email;

public interface EmailSender {
    void send(String to, String subject, String body);
}
