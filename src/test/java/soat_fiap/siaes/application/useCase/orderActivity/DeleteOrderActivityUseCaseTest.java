package soat_fiap.siaes.application.useCase.orderActivity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;

import java.util.UUID;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DeleteOrderActivityUseCaseTest {

    @Mock
    private OrderActivityGateway gateway;

    @InjectMocks
    private DeleteOrderActivityUseCase useCase;

    @Test
    void shouldDeleteOrderActivity() {
        UUID id = UUID.randomUUID();
        useCase.execute(id);
        verify(gateway).deleteById(id);
    }
}
