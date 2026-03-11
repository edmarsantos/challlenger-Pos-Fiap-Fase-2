package soat_fiap.siaes.application.useCase.serviceLabor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByIdServiceLaborUseCaseTest {

    @Mock
    private ServiceLaborGateway gateway;

    @InjectMocks
    private FindByIdServiceLaborUseCase findByIdServiceLaborUseCase;

    @Test
    void shouldReturnServiceLaborById() {
        UUID id = UUID.randomUUID();
        ServiceLaborResponse expectedResponse = new ServiceLaborResponse(id.toString(), "Troca de Óleo",
                new BigDecimal("100.00"));

        when(gateway.findByIdResponse(id)).thenReturn(expectedResponse);

        ServiceLaborResponse response = findByIdServiceLaborUseCase.execute(id);

        assertEquals(expectedResponse, response);
        verify(gateway).findByIdResponse(id);
    }
}
