package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.gateways.token.ServiceOrderTokenGateway;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.domain.serviceOrderToken.ServiceOrderToken;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GenerateApprovalLinkUseCaseTest {

    @Mock
    private ServiceOrderGateway serviceOrderGateway;

    @Mock
    private ServiceOrderTokenGateway tokenGateway;

    @InjectMocks
    private GenerateApprovalLinkUseCase useCase;

    @Test
    void shouldGenerateApprovalLinkSuccessfully() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String baseUrl = "http://localhost:8080";

        ReflectionTestUtils.setField(useCase, "baseUrl", baseUrl);

        ServiceOrderDomain order = new ServiceOrderDomain(
                serviceOrderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        when(serviceOrderGateway.findByIdDomain(serviceOrderId)).thenReturn(order);

        String link = useCase.execute(serviceOrderId);

        assertNotNull(link);
        assertTrue(link.startsWith(baseUrl));
        assertTrue(link.contains("/client/service-orders/approval?token="));
        verify(serviceOrderGateway).findByIdDomain(serviceOrderId);
        verify(tokenGateway).save(any(ServiceOrderToken.class));
    }

    @Test
    void shouldThrowExceptionWhenServiceOrderDoesNotExist() {
        UUID nonExistentOrderId = UUID.randomUUID();

        when(serviceOrderGateway.findByIdDomain(nonExistentOrderId))
                .thenThrow(new IllegalArgumentException("Service order not found"));

        assertThrows(
                IllegalArgumentException.class,
                () -> useCase.execute(nonExistentOrderId));

        verify(serviceOrderGateway).findByIdDomain(nonExistentOrderId);
        verify(tokenGateway, never()).save(any());
    }

    @Test
    void shouldCreateTokenWithSevenDayExpiration() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String baseUrl = "http://localhost:8080";

        ReflectionTestUtils.setField(useCase, "baseUrl", baseUrl);

        ServiceOrderDomain order = new ServiceOrderDomain(
                serviceOrderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        when(serviceOrderGateway.findByIdDomain(serviceOrderId)).thenReturn(order);

        ArgumentCaptor<ServiceOrderToken> tokenCaptor = ArgumentCaptor.forClass(ServiceOrderToken.class);

        useCase.execute(serviceOrderId);

        verify(tokenGateway).save(tokenCaptor.capture());

        ServiceOrderToken savedToken = tokenCaptor.getValue();
        assertNotNull(savedToken);
        assertNotNull(savedToken.getToken());
        assertEquals(serviceOrderId, savedToken.getServiceOrderId());

        LocalDateTime expectedExpiration = LocalDateTime.now().plusDays(7);
        assertTrue(savedToken.getExpiration().isAfter(LocalDateTime.now().plusDays(6)));
        assertTrue(savedToken.getExpiration().isBefore(LocalDateTime.now().plusDays(8)));
    }

    @Test
    void shouldPersistTokenBeforeReturningLink() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String baseUrl = "http://localhost:8080";

        ReflectionTestUtils.setField(useCase, "baseUrl", baseUrl);

        ServiceOrderDomain order = new ServiceOrderDomain(
                serviceOrderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        when(serviceOrderGateway.findByIdDomain(serviceOrderId)).thenReturn(order);

        useCase.execute(serviceOrderId);

        verify(tokenGateway, times(1)).save(any(ServiceOrderToken.class));
    }

    @Test
    void shouldGenerateLinkWithCorrectFormat() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String baseUrl = "https://production.example.com";

        ReflectionTestUtils.setField(useCase, "baseUrl", baseUrl);

        ServiceOrderDomain order = new ServiceOrderDomain(
                serviceOrderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        when(serviceOrderGateway.findByIdDomain(serviceOrderId)).thenReturn(order);

        String link = useCase.execute(serviceOrderId);

        assertTrue(link.matches(baseUrl + "/client/service-orders/approval\\?token=[a-f0-9-]+"));
    }

    @Test
    void shouldGenerateUniqueTokenForEachCall() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String baseUrl = "http://localhost:8080";

        ReflectionTestUtils.setField(useCase, "baseUrl", baseUrl);

        ServiceOrderDomain order = new ServiceOrderDomain(
                serviceOrderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        when(serviceOrderGateway.findByIdDomain(serviceOrderId)).thenReturn(order);

        String link1 = useCase.execute(serviceOrderId);
        String link2 = useCase.execute(serviceOrderId);

        assertNotEquals(link1, link2);
        verify(tokenGateway, times(2)).save(any(ServiceOrderToken.class));
    }

    @Test
    void shouldCallGatewaysInCorrectOrder() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID vehicleId = UUID.randomUUID();
        String baseUrl = "http://localhost:8080";

        ReflectionTestUtils.setField(useCase, "baseUrl", baseUrl);

        ServiceOrderDomain order = new ServiceOrderDomain(
                serviceOrderId, vehicleId, userId,
                LocalDateTime.now(), null,
                ServiceOrderStatus.AGUARDANDO_APROVACAO);

        when(serviceOrderGateway.findByIdDomain(serviceOrderId)).thenReturn(order);

        useCase.execute(serviceOrderId);

        var inOrder = inOrder(serviceOrderGateway, tokenGateway);
        inOrder.verify(serviceOrderGateway).findByIdDomain(serviceOrderId);
        inOrder.verify(tokenGateway).save(any(ServiceOrderToken.class));
    }
}
