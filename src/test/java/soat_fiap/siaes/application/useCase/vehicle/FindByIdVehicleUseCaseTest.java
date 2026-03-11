package soat_fiap.siaes.application.useCase.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindByIdVehicleUseCaseTest {

    @Mock
    private VehicleGateway gateway;

    @InjectMocks
    private FindByIdVehicleUseCase useCase;

    @Test
    void shouldFindVehicleById() {
        UUID id = UUID.randomUUID();

        VehicleResponse response = new VehicleResponse(
                id,
                "ABC1234",
                "Toyota",
                "Corolla",
                2022
        );

        when(gateway.findByIdResponse(id)).thenReturn(response);

        VehicleResponse result = useCase.execute(id);

        assertEquals(response, result);
        verify(gateway).findByIdResponse(id);
    }
}
