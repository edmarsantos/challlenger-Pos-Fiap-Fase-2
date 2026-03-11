package soat_fiap.siaes.application.useCase.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.interfaces.vehicle.dto.UpdateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateVehicleUseCaseTest {

    @Mock
    private VehicleGateway gateway;

    @InjectMocks
    private UpdateVehicleUseCase useCase;

    @Test
    void shouldThrowExceptionWhenVehicleDoesNotExist() {
        UUID id = UUID.randomUUID();
        UpdateVehicleRequest request =
                new UpdateVehicleRequest("ABC1234", "Toyota", "Corolla", 2022);

        when(gateway.existsById(id)).thenReturn(false);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> useCase.execute(id, request));

        assertEquals("Veiculo informado não existe", exception.getMessage());

        verify(gateway).existsById(id);
        verify(gateway, never()).existsByPlateAndIdNot(any(), any());
        verify(gateway, never()).persist(any());
    }

    @Test
    void shouldThrowExceptionWhenPlateAlreadyInUse() {
        UUID id = UUID.randomUUID();
        UpdateVehicleRequest request =
                new UpdateVehicleRequest("ABC1234", "Toyota", "Corolla", 2022);

        when(gateway.existsById(id)).thenReturn(true);
        when(gateway.existsByPlateAndIdNot("ABC1234", id)).thenReturn(true);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> useCase.execute(id, request));

        assertEquals(
                "A placa 'ABC1234' já está em uso.",
                exception.getMessage()
        );

        verify(gateway).existsById(id);
        verify(gateway).existsByPlateAndIdNot("ABC1234", id);
        verify(gateway, never()).persist(any());
    }

    @Test
    void shouldUpdateVehicleSuccessfully() {
        UUID id = UUID.randomUUID();
        UpdateVehicleRequest request =
                new UpdateVehicleRequest("ABC1234", "Toyota", "Corolla", 2022);

        VehicleResponse response = new VehicleResponse(
                id,
                "ABC1234",
                "Toyota",
                "Corolla",
                2022
        );

        when(gateway.existsById(id)).thenReturn(true);
        when(gateway.existsByPlateAndIdNot("ABC1234", id)).thenReturn(false);
        when(gateway.persist(any(VehicleDomain.class))).thenReturn(response);

        VehicleResponse result = useCase.execute(id, request);

        assertEquals(response, result);

        ArgumentCaptor<VehicleDomain> captor =
                ArgumentCaptor.forClass(VehicleDomain.class);

        verify(gateway).persist(captor.capture());

        VehicleDomain saved = captor.getValue();
        assertEquals(id, saved.getId());
        assertEquals("ABC1234", saved.getPlate());
        assertEquals("Toyota", saved.getBrand());
        assertEquals("Corolla", saved.getModel());
        assertEquals(2022, saved.getYear());
    }
}
