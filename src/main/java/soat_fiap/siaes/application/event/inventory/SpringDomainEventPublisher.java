package soat_fiap.siaes.application.event.inventory;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.gateways.inventory.shared.DomainEventPublisher;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SpringDomainEventPublisher implements DomainEventPublisher {

    private final ApplicationEventPublisher publisher;

    @Override
    public void publishAll(List<Object> events) {
        if (events == null || events.isEmpty()) return;
        events.forEach(publisher::publishEvent);
    }
}