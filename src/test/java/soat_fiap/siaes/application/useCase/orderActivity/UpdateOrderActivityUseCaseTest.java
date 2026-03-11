package soat_fiap.siaes.application.useCase.orderActivity;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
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
class UpdateOrderActivityUseCaseTest {

    @Mock
    private OrderActivityGateway gateway;
    @Mock
    private CreateOrderItemUseCase createOrderItemUseCase;
    @Mock
    private ServiceLaborGateway serviceLaborGateway;

    @InjectMocks
    private UpdateOrderActivityUseCase useCase;

    @Test
    void shouldUpdateOrderActivitySuccessfully() {
        UUID id = UUID.randomUUID();
        UUID serviceLaborId = UUID.randomUUID();
        AddOrderActivityRequest request = new AddOrderActivityRequest(
                UUID.randomUUID(),
                serviceLaborId,
                Collections.singletonList(new AddOrderItemRequest(id, UUID.randomUUID(), 1)));

        OrderActivityDomain savedActivity = mock(OrderActivityDomain.class);
        when(savedActivity.getId()).thenReturn(id);
        OrderActivityResponse expectedResponse = mock(OrderActivityResponse.class);

        when(gateway.existsById(id)).thenReturn(false);

        when(gateway.existsById(id)).thenReturn(false);

        when(serviceLaborGateway.existsById(serviceLaborId)).thenReturn(false);

        when(gateway.persist(any(OrderActivityDomain.class))).thenReturn(savedActivity);
        when(gateway.findByIdResponse(id)).thenReturn(expectedResponse);

        OrderActivityResponse result = useCase.execute(id, request);

        assertNotNull(result);
        verify(createOrderItemUseCase, times(1)).execute(any());
    }
}
