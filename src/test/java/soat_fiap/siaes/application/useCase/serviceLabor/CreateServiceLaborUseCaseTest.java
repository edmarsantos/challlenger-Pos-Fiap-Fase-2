package soat_fiap.siaes.application.useCase.serviceLabor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateServiceLaborUseCaseTest {

    @Mock
    private ServiceLaborGateway gateway;

    @InjectMocks
    private CreateServiceLaborUseCase createServiceLaborUseCase;

    @Test
    void shouldCreateServiceLaborSuccessfully() {
        ServiceLaborDomain domain = new ServiceLaborDomain(null, "Troca de Óleo", new BigDecimal("100.00"));
        ServiceLaborResponse expectedResponse = new ServiceLaborResponse(UUID.randomUUID().toString(), "Troca de Óleo",
                new BigDecimal("100.00"));

        when(gateway.existsByDescription("Troca de Óleo")).thenReturn(false);
        when(gateway.persist(domain)).thenReturn(expectedResponse);

        ServiceLaborResponse response = createServiceLaborUseCase.execute(domain);

        assertEquals(expectedResponse, response);
        verify(gateway).persist(domain);
    }

    @Test
    void shouldThrowExceptionWhenDescriptionAlreadyExists() {
        ServiceLaborDomain domain = new ServiceLaborDomain(null, "Troca de Óleo", new BigDecimal("100.00"));

        when(gateway.existsByDescription("Troca de Óleo")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> createServiceLaborUseCase.execute(domain));
        assertEquals("Já existe um serviço com essa descrição.", exception.getMessage());
        verify(gateway, never()).persist(any());
    }
}
