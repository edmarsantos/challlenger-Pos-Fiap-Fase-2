package soat_fiap.siaes.application.useCase.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateVehicleUseCaseTest {

    @Mock
    private VehicleGateway gateway;

    @InjectMocks
    private CreateVehicleUseCase useCase;

    @Test
    void shouldCreateVehicleWhenPlateDoesNotExist() {
        VehicleDomain domain = new VehicleDomain(
                UUID.randomUUID(),
                "abc-1234",
                "Toyota",
                "Corolla",
                2022
        );

        VehicleResponse response = mock(VehicleResponse.class);

        when(gateway.existsByPlate("ABC1234")).thenReturn(false);
        when(gateway.persist(domain)).thenReturn(response);

        VehicleResponse result = useCase.execute(domain);

        assertNotNull(result);
        assertEquals(response, result);

        verify(gateway).existsByPlate("ABC1234");
        verify(gateway).persist(domain);
    }

    @Test
    void shouldThrowExceptionWhenPlateAlreadyExists() {
        VehicleDomain domain = new VehicleDomain(
                UUID.randomUUID(),
                "abc-1234",
                "Toyota",
                "Corolla",
                2022
        );

        when(gateway.existsByPlate("ABC1234")).thenReturn(true);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> useCase.execute(domain));

        assertEquals(
                "A placa 'ABC1234' já está em uso.",
                exception.getMessage()
        );

        verify(gateway).existsByPlate("ABC1234");
        verify(gateway, never()).persist(any());
    }

}
