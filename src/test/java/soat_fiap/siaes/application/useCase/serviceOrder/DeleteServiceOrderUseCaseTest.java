package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;

import java.util.UUID;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DeleteServiceOrderUseCaseTest {

    @Mock
    private ServiceOrderGateway gateway;

    @InjectMocks
    private DeleteServiceOrderUseCase useCase;

    @Test
    void shouldDeleteServiceOrderSuccessfully() {
        UUID id = UUID.randomUUID();

        useCase.execute(id);

        verify(gateway).deleteById(id);
    }
}
