package soat_fiap.siaes.application.event.inventory;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

import static org.mockito.Mockito.*;


class SpringDomainEventPublisherTest {

    private final ApplicationEventPublisher applicationEventPublisher =
            Mockito.mock(ApplicationEventPublisher.class);

    private final SpringDomainEventPublisher domainEventPublisher =
            new SpringDomainEventPublisher(applicationEventPublisher);

    @Test
    void shouldNotPublishWhenEventsIsNull() {
        domainEventPublisher.publishAll(null);

        verifyNoInteractions(applicationEventPublisher);
    }

    @Test
    void shouldNotPublishWhenEventsIsEmpty() {
        domainEventPublisher.publishAll(List.of());

        verifyNoInteractions(applicationEventPublisher);
    }

    @Test
    void shouldPublishAllEvents() {
        Object event1 = new Object();
        Object event2 = new Object();

        domainEventPublisher.publishAll(List.of(event1, event2));

        verify(applicationEventPublisher).publishEvent(event1);
        verify(applicationEventPublisher).publishEvent(event2);
        verifyNoMoreInteractions(applicationEventPublisher);
    }
}
