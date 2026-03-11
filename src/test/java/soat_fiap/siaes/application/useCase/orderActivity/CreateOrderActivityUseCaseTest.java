package soat_fiap.siaes.application.useCase.orderActivity;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.orderItem.CreateOrderItemUseCase;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.AddOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateOrderActivityUseCaseTest {

    @Mock
    private OrderActivityGateway gateway;
    @Mock
    private CreateOrderItemUseCase createOrderItemUseCase;
    @Mock
    private ServiceLaborGateway serviceLaborGateway;
    @Mock
    private ServiceOrderGateway serviceOrderGateway;

    @InjectMocks
    private CreateOrderActivityUseCase useCase;

    @Test
    void shouldCreateOrderActivitySuccessfully() {
        UUID serviceOrderId = UUID.randomUUID();
        UUID serviceLaborId = UUID.randomUUID();
        AddOrderItemRequest itemRequest = new AddOrderItemRequest(null, UUID.randomUUID(), 1);
        AddOrderActivityRequest request = new AddOrderActivityRequest(
                serviceOrderId,
                serviceLaborId,
                Collections.singletonList(itemRequest));

        OrderActivityDomain savedActivity = mock(OrderActivityDomain.class);
        when(savedActivity.getId()).thenReturn(UUID.randomUUID());

        OrderActivityResponse expectedResponse = mock(OrderActivityResponse.class);

        when(serviceOrderGateway.existsById(serviceOrderId)).thenReturn(true);
        when(serviceLaborGateway.existsById(serviceLaborId)).thenReturn(true);
        when(gateway.persist(any(OrderActivityDomain.class))).thenReturn(savedActivity);
        when(gateway.findByIdResponse(savedActivity.getId())).thenReturn(expectedResponse);

        OrderActivityResponse result = useCase.execute(request);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(serviceOrderGateway).existsById(serviceOrderId);
        verify(serviceLaborGateway).existsById(serviceLaborId);
        verify(gateway).persist(any(OrderActivityDomain.class));
        verify(createOrderItemUseCase, times(1)).execute(any(AddOrderItemRequest.class));
    }

    @Test
    void shouldThrowExceptionWhenServiceOrderNotFound() {
        AddOrderActivityRequest request = new AddOrderActivityRequest(UUID.randomUUID(), UUID.randomUUID(),
                Collections.emptyList());
        when(serviceOrderGateway.existsById(request.serviceOrderId())).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> useCase.execute(request));
    }

    @Test
    void shouldThrowExceptionWhenServiceLaborNotFound() {
        AddOrderActivityRequest request = new AddOrderActivityRequest(UUID.randomUUID(), UUID.randomUUID(),
                Collections.emptyList());
        when(serviceOrderGateway.existsById(request.serviceOrderId())).thenReturn(true);
        when(serviceLaborGateway.existsById(request.serviceLaborId())).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> useCase.execute(request));
    }
}
