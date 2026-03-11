package soat_fiap.siaes.application.useCase.serviceLabor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindAllServiceLaborUseCaseTest {

    @Mock
    private ServiceLaborGateway gateway;

    @InjectMocks
    private FindAllServiceLaborUseCase findAllServiceLaborUseCase;

    @Test
    void shouldReturnPageOfServiceLabors() {
        PageResponse<ServiceLaborResponse> pageResponse = new PageResponse<>(Collections.emptyList(), 0, 10, 0, 0);

        when(gateway.findAll(0, 10)).thenReturn(pageResponse);

        PageResponse<ServiceLaborResponse> response = findAllServiceLaborUseCase.execute(0, 10);

        assertNotNull(response);
        assertEquals(pageResponse, response);
        verify(gateway).findAll(0, 10);
    }
}
