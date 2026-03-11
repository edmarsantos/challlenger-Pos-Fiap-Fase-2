package soat_fiap.siaes.application.useCase.serviceOrder;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.time.LocalDateTime;
@Component
@RequiredArgsConstructor
public class ApproveOrRejectByTokenUseCase {

    private final ServiceOrderGateway serviceOrderGateway;
    private final ServiceOrderTokenGateway tokenGateway;

    @Transactional
    public ServiceOrderResponse execute(String token, ServiceOrderStatus newStatus) {

        var orderToken = tokenGateway.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Token inválido"));

        if (orderToken.getExpiration().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Token expirado");
        }

        // Token guarda somente o ID da OS (Domain puro)
        var serviceOrderId = orderToken.getServiceOrderId();

        ServiceOrderDomain order = serviceOrderGateway.findByIdDomain(serviceOrderId);

        if (order.getStatus() != ServiceOrderStatus.AGUARDANDO_APROVACAO) {
            throw new IllegalStateException("Status inválido");
        }

        // Só permite aprovação/reprovação via token
        if (newStatus != ServiceOrderStatus.APROVADO_CLIENTE
                && newStatus != ServiceOrderStatus.REPROVADO_CLIENTE) {
            throw new IllegalArgumentException("Novo status inválido para aprovação por token");
        }

        order.updateStatus(newStatus);
        serviceOrderGateway.updateStatus(order);

        tokenGateway.delete(orderToken);

        return serviceOrderGateway.findByIdResponseForce(order.getId());
    }
}

