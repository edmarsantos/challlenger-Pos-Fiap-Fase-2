package soat_fiap.siaes.application.useCase.serviceOrder;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GenerateApprovalLinkUseCase {

    private final ServiceOrderGateway serviceOrderGateway;
    private final ServiceOrderTokenGateway tokenGateway;

    @Value("${app.base-url}")
    private String baseUrl;

    public String execute(UUID serviceOrderId) {

        // ✅ Só valida se a OS existe (sem usar Entity / Infra aqui)
        serviceOrderGateway.findByIdDomain(serviceOrderId);


        String token = UUID.randomUUID().toString();

        ServiceOrderToken orderToken = new ServiceOrderToken(
                null,
                token,
                serviceOrderId,
                LocalDateTime.now().plusDays(7)
        );

        tokenGateway.save(orderToken);

        return baseUrl + "/client/service-orders/approval?token=" + token;
    }
}
