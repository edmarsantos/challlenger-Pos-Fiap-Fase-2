package soat_fiap.siaes.domain.orderActivity;

import java.util.UUID;

public class OrderActivityDomain {

    private UUID id;
    private final UUID serviceOrderId;
    private final UUID serviceLaborId;

    public OrderActivityDomain(UUID serviceOrderId, UUID serviceLaborId) {
        this.serviceOrderId = serviceOrderId;
        this.serviceLaborId = serviceLaborId;
    }

    public OrderActivityDomain(UUID id, UUID serviceOrderId, UUID serviceLaborId) {
        this.id = id;
        this.serviceOrderId = serviceOrderId;
        this.serviceLaborId = serviceLaborId;
    }

    public UUID getId() {
        return id;
    }

    public UUID getServiceOrderId() {
        return serviceOrderId;
    }

    public UUID getServiceLaborId() {
        return serviceLaborId;
    }
}
