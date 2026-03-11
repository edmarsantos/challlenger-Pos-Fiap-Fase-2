package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.helper.HelperUseCase;
import soat_fiap.siaes.application.useCase.inventory.part.ProcessStockOperationUseCase;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;
import java.time.LocalDateTime;


import java.util.List;
import java.util.UUID;

public class UpdateStatusServiceOrderUseCase {

    private final ServiceOrderGateway gateway;
    private final HelperUseCase helperUseCase;
    private final ProcessStockOperationUseCase processStockOperationUseCase;
    private final ServiceOrderEventPublisher eventPublisher;
    private final ServiceOrderTokenGateway tokenGateway;

    public UpdateStatusServiceOrderUseCase(
            ServiceOrderGateway gateway,
            HelperUseCase helperUseCase,
            ProcessStockOperationUseCase processStockOperationUseCase,
            ServiceOrderEventPublisher eventPublisher,
            ServiceOrderTokenGateway tokenGateway
    ) {
        this.gateway = gateway;
        this.helperUseCase = helperUseCase;
        this.processStockOperationUseCase = processStockOperationUseCase;
        this.eventPublisher = eventPublisher;
        this.tokenGateway = tokenGateway;
    }


    public ServiceOrderResponse execute(UUID id, ServiceOrderStatus newStatus) {
        var serviceOrder = gateway.findByIdDomain(id);
        var usuarioLogado = helperUseCase.carregarUsuarioEximioJWTDomain();

        validatePermissionForStatusDomain(
                serviceOrder.getStatus(),
                newStatus,
                usuarioLogado.getRole()
        );

        var items = gateway.loadStockItems(id);
        try {
            processStock(newStatus, items);

            serviceOrder.updateStatus(newStatus);
            gateway.updateStatus(serviceOrder);

            if (newStatus == ServiceOrderStatus.AGUARDANDO_APROVACAO) {

                String tokenValue = java.util.UUID.randomUUID().toString();

                var token = new ServiceOrderToken(
                        null,
                        tokenValue,
                        serviceOrder.getId(),
                        LocalDateTime.now().plusHours(24)
                );

                tokenGateway.save(token);

                eventPublisher.publishAwaitingApproval(serviceOrder, tokenValue);
            }

        } catch (Exception ex) {
            serviceOrder.updateStatus(ServiceOrderStatus.AGUARDANDO_ESTOQUE);
            gateway.updateStatus(serviceOrder);
        }
        return gateway.findByIdResponseForce(id);
    }

    private void processStock(ServiceOrderStatus status, List<ServiceOrderStockItemDTO> items) {
        MovementType movementType = toMovementType(status);
        if (movementType == null || items == null || items.isEmpty()) return;

        items.forEach(item ->
                processStockOperationUseCase.execute(
                        item.partId(),
                        movementType,
                        item.quantity()
                )
        );
    }

    private MovementType toMovementType(ServiceOrderStatus status) {
        return switch (status) {
            case APROVADO_CLIENTE -> MovementType.SAIDA_OS;
            case REPROVADO_CLIENTE -> MovementType.DEVOLUCAO_OS;
            case EM_EXECUCAO      -> MovementType.AJUSTE;
            default -> null;
        };
    }

    private void validatePermissionForStatusDomain(
            ServiceOrderStatus status,
            ServiceOrderStatus novoStatus,
            String role
    ) {
        ServiceOrderStatus.validatePermissionForStatusDomain(
                status,
                novoStatus,
                RoleEnum.valueOf(role.toUpperCase())
        );
    }
}
