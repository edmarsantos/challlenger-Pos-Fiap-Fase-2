package soat_fiap.siaes.application.useCase.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindByPlateVehicleUseCaseTest {

    @Mock
    private VehicleGateway gateway;

    @InjectMocks
    private FindByPlateVehicleUseCase useCase;

    @Test
    void shouldFindVehicleByPlate() {
        String plate = "ABC1234";

        VehicleResponse response = new VehicleResponse(
                null,
                plate,
                "Toyota",
                "Corolla",
                2022
        );

        when(gateway.findByPlate(plate)).thenReturn(response);

        VehicleResponse result = useCase.execute(plate);

        assertEquals(response, result);
        verify(gateway).findByPlate(plate);
    }
}
