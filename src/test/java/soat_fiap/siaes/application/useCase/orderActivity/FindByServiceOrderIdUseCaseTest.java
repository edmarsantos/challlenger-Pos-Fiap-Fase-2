package soat_fiap.siaes.application.useCase.orderActivity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByServiceOrderIdUseCaseTest {

    @Mock
    private OrderActivityGateway gateway;

    @InjectMocks
    private FindByServiceOrderIdUseCase useCase;

    @Test
    void shouldFindOrderActivitiesByServiceOrderId() {
        UUID serviceOrderId = UUID.randomUUID();
        List<OrderActivityResponse> expectedList = Collections.singletonList(mock(OrderActivityResponse.class));
        when(gateway.findByServiceOrder(serviceOrderId)).thenReturn(expectedList);

        List<OrderActivityResponse> result = useCase.execute(serviceOrderId);

        assertNotNull(result);
        assertEquals(expectedList, result);
        verify(gateway).findByServiceOrder(serviceOrderId);
    }
}
