package soat_fiap.siaes.infrastructure.events;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.useCase.serviceOrder.ServiceOrderEventPublisher;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;

@Component
public class SpringServiceOrderEventPublisher implements ServiceOrderEventPublisher {

    private final ApplicationEventPublisher publisher;

    public SpringServiceOrderEventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void publishAwaitingApproval(ServiceOrderDomain order, String token) {
        publisher.publishEvent(new ServiceOrderAwaitingApprovalEvent(order, token));
    }
}
