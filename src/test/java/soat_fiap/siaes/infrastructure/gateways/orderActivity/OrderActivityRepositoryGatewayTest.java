package soat_fiap.siaes.infrastructure.gateways.orderActivity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.repository.OrderActivityJpaRepository;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderActivityRepositoryGatewayTest {

    @Mock
    private OrderActivityJpaRepository repository;

    @InjectMocks
    private OrderActivityRepositoryGateway gateway;

    @Test
    void shouldFindByServiceOrder() {
        UUID orderId = UUID.randomUUID();
        when(repository.findByServiceOrderId(orderId)).thenReturn(Collections.emptyList());

        List<OrderActivityResponse> result = gateway.findByServiceOrder(orderId);

        assertNotNull(result);
        verify(repository).findByServiceOrderId(orderId);
    }
}
