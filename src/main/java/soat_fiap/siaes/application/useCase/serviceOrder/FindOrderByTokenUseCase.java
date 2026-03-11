package soat_fiap.siaes.application.useCase.serviceOrder;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.time.LocalDateTime;

/**
 * Use Case responsável por:
 *  - Validar token de aprovação/reprovação
 *  - Verificar expiração
 *  - Retornar a Ordem de Serviço associada (para exibir no template)
 *
 * Usado no fluxo CLIENTE:
 *  GET /client/service-orders/approval?token=...
 */

@Component
@RequiredArgsConstructor
public class FindOrderByTokenUseCase {

    private final ServiceOrderTokenGateway tokenGateway;
    private final ServiceOrderGateway serviceOrderGateway;

    public ServiceOrderResponse execute(String token) {

        var orderToken = tokenGateway.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Token inválido"));

        if (orderToken.getExpiration().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Token expirado");
        }

        // Token tem serviceOrderId (domain puro)
        return serviceOrderGateway.findByIdResponse(orderToken.getServiceOrderId());
    }
}

