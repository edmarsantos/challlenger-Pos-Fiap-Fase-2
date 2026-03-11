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
class UpdateServiceLaborUseCaseTest {

    @Mock
    private ServiceLaborGateway gateway;

    @InjectMocks
    private UpdateServiceLaborUseCase updateServiceLaborUseCase;

    @Test
    void shouldUpdateServiceLaborSuccessfully() {
        UUID id = UUID.randomUUID();
        ServiceLaborDomain domain = new ServiceLaborDomain(id, "Troca de Óleo", new BigDecimal("150.00"));
        ServiceLaborResponse expectedResponse = new ServiceLaborResponse(id.toString(), "Troca de Óleo",
                new BigDecimal("150.00"));

        when(gateway.existsById(id)).thenReturn(false);
        when(gateway.existsByDescriptionAndIdNot("Troca de Óleo", id)).thenReturn(false);
        when(gateway.persist(domain)).thenReturn(expectedResponse);

        ServiceLaborResponse response = updateServiceLaborUseCase.execute(domain);

        assertEquals(expectedResponse, response);
        verify(gateway).persist(domain);
    }

    @Test
    void shouldThrowExceptionWhenServiceDoesNotExist_OrLogicIsBugged() {
        UUID id = UUID.randomUUID();
        ServiceLaborDomain domain = new ServiceLaborDomain(id, "Troca de Óleo", new BigDecimal("150.00"));

        when(gateway.existsById(id)).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> updateServiceLaborUseCase.execute(domain));
        assertEquals("Serviço informado não existe", exception.getMessage());
        verify(gateway, never()).persist(any());
    }

    @Test
    void shouldThrowExceptionWhenDescriptionExistsForAnotherService() {
        UUID id = UUID.randomUUID();
        ServiceLaborDomain domain = new ServiceLaborDomain(id, "Troca de Óleo", new BigDecimal("150.00"));

        when(gateway.existsById(id)).thenReturn(false);
        when(gateway.existsByDescriptionAndIdNot("Troca de Óleo", id)).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> updateServiceLaborUseCase.execute(domain));
        assertEquals("Já existe um serviço com essa descrição.", exception.getMessage());
        verify(gateway, never()).persist(any());
    }
}
