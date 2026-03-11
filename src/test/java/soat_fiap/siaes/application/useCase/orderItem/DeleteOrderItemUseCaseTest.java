package soat_fiap.siaes.application.useCase.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;

import java.util.UUID;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DeleteOrderItemUseCaseTest {

    @Mock
    private OrderItemGateway gateway;

    @InjectMocks
    private DeleteOrderItemUseCase useCase;

    @Test
    void shouldDeleteOrderItem() {
        UUID id = UUID.randomUUID();
        useCase.execute(id);
        verify(gateway).deleteById(id);
    }
}
