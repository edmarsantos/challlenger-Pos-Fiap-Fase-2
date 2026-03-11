package soat_fiap.siaes.application.useCase.serviceOrder;

import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;

public interface ServiceOrderEventPublisher {
    void publishAwaitingApproval(ServiceOrderDomain order, String token);
}
