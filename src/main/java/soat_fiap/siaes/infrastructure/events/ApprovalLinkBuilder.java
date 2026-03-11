package soat_fiap.siaes.infrastructure.events;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ApprovalLinkBuilder {

    @Value("${app.base-url}")
    private String baseUrl;

    public String build(UUID serviceOrderId, String token) {
        return baseUrl + "/client/service-orders/approval?token=" + token;
    }
}
