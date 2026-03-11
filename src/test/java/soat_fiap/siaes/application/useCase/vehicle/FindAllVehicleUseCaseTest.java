package soat_fiap.siaes.application.useCase.vehicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.vechicle.VehicleGateway;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindAllVehicleUseCaseTest {

    @Mock
    private VehicleGateway gateway;

    @InjectMocks
    private FindAllVehicleUseCase useCase;

    @Test
    void shouldReturnPagedVehicles() {
        int page = 0;
        int size = 10;

        PageResponse<VehicleResponse> pageResponse =
                new PageResponse<>(
                        List.of(),
                        page,
                        size,
                        0L,
                        0
                );


        when(gateway.findAll(page, size)).thenReturn(pageResponse);

        PageResponse<VehicleResponse> result = useCase.execute(page, size);

        assertEquals(pageResponse, result);
        verify(gateway).findAll(page, size);
    }

    @Test
    void shouldReturnEmptyPage() {
        PageResponse<VehicleResponse> emptyPage =
                new PageResponse<>(
                        List.of(),
                        1,
                        5,
                        0L,
                        0
                );


        when(gateway.findAll(1, 5)).thenReturn(emptyPage);

        PageResponse<VehicleResponse> result = useCase.execute(1, 5);

        assertEquals(emptyPage, result);
        verify(gateway).findAll(1, 5);
    }
}
