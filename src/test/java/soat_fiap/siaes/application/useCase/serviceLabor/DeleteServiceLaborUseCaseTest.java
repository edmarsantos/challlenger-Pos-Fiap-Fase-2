package soat_fiap.siaes.application.useCase.serviceLabor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteServiceLaborUseCaseTest {

    @Mock
    private ServiceLaborGateway gateway;

    @InjectMocks
    private DeleteServiceLaborUseCase deleteServiceLaborUseCase;

    @Test
    void shouldDeleteServiceLaborSuccessfully() {
        UUID id = UUID.randomUUID();

        when(gateway.existsById(id)).thenReturn(false);

        deleteServiceLaborUseCase.execute(id);

        verify(gateway).deleteById(id);
    }

    @Test
    void shouldThrowExceptionWhenServiceDoesNotExist_OrLogicIsBugged() {
        UUID id = UUID.randomUUID();

        when(gateway.existsById(id)).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> deleteServiceLaborUseCase.execute(id));
        assertEquals("Serviço informado não existe", exception.getMessage());
        verify(gateway, never()).deleteById(id);
    }
}
