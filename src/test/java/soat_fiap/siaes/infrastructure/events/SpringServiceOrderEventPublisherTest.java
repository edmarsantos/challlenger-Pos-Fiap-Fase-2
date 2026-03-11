package soat_fiap.siaes.infrastructure.events;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SpringServiceOrderEventPublisherTest {

    @Mock
    private ApplicationEventPublisher publisher;

    @InjectMocks
    private SpringServiceOrderEventPublisher eventPublisher;

    @Test
    void shouldPublishAwaitingApprovalEvent() {
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "test-token-123";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                vehicleId,
                userId,
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        eventPublisher.publishAwaitingApproval(order, token);

        verify(publisher, times(1)).publishEvent(any(ServiceOrderAwaitingApprovalEvent.class));
    }

    @Test
    void shouldPublishEventWithCorrectOrderData() {
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "event-data-token";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                vehicleId,
                userId,
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ArgumentCaptor<ServiceOrderAwaitingApprovalEvent> eventCaptor = ArgumentCaptor
                .forClass(ServiceOrderAwaitingApprovalEvent.class);

        eventPublisher.publishAwaitingApproval(order, token);

        verify(publisher).publishEvent(eventCaptor.capture());

        ServiceOrderAwaitingApprovalEvent capturedEvent = eventCaptor.getValue();
        assertNotNull(capturedEvent);
        assertEquals(order, capturedEvent.order());
        assertEquals(orderId, capturedEvent.order().getId());
        assertEquals(ServiceOrderStatus.AGUARDANDO_APROVACAO, capturedEvent.order().getStatus());
    }

    @Test
    void shouldPublishEventWithCorrectToken() {
        UUID orderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String token = "token-verification-test";

        ServiceOrderDomain order = new ServiceOrderDomain(
                orderId,
                vehicleId,
                userId,
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ArgumentCaptor<ServiceOrderAwaitingApprovalEvent> eventCaptor = ArgumentCaptor
                .forClass(ServiceOrderAwaitingApprovalEvent.class);

        eventPublisher.publishAwaitingApproval(order, token);

        verify(publisher).publishEvent(eventCaptor.capture());

        ServiceOrderAwaitingApprovalEvent capturedEvent = eventCaptor.getValue();
        assertNotNull(capturedEvent);
        assertEquals(token, capturedEvent.token());
    }

    @Test
    void shouldPublishMultipleEvents() {
        ServiceOrderDomain order1 = new ServiceOrderDomain(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        ServiceOrderDomain order2 = new ServiceOrderDomain(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDateTime.now(),
                null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        eventPublisher.publishAwaitingApproval(order1, "token1");
        eventPublisher.publishAwaitingApproval(order2, "token2");

        verify(publisher, times(2)).publishEvent(any(ServiceOrderAwaitingApprovalEvent.class));
    }

    @Test
    void shouldCreateEventPublisherWithApplicationEventPublisher() {
        ApplicationEventPublisher mockPublisher = mock(ApplicationEventPublisher.class);

        SpringServiceOrderEventPublisher publisher = new SpringServiceOrderEventPublisher(mockPublisher);

        assertNotNull(publisher);
    }
}
