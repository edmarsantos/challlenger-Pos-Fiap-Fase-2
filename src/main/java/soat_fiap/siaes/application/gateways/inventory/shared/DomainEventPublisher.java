package soat_fiap.siaes.application.gateways.inventory.shared;

import java.util.List;

public interface DomainEventPublisher {
    void publishAll(List<Object> events);
}
