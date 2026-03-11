package soat_fiap.siaes.infrastructure.events;

import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;

public record ServiceOrderAwaitingApprovalEvent(
        ServiceOrderDomain order,
        String token
) { }
