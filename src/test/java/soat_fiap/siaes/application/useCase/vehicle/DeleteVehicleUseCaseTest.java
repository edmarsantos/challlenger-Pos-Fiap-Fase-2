package soat_fiap.siaes.application.useCase.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteVehicleUseCaseTest {

    @Mock
    private VehicleGateway gateway;

    @InjectMocks
    private DeleteVehicleUseCase useCase;

    @Test
    void shouldDeleteVehicleWhenExists() {
        UUID id = UUID.randomUUID();

        when(gateway.existsById(id)).thenReturn(true);

        assertDoesNotThrow(() -> useCase.execute(id));

        verify(gateway).existsById(id);
        verify(gateway).deleteById(id);
    }

    @Test
    void shouldThrowExceptionWhenVehicleDoesNotExist() {
        UUID id = UUID.randomUUID();

        when(gateway.existsById(id)).thenReturn(false);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> useCase.execute(id));

        assertEquals("Veiculo informado não existe", exception.getMessage());

        verify(gateway).existsById(id);
        verify(gateway, never()).deleteById(any());
    }
}
