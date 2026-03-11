package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.helper.HelperUseCase;
import soat_fiap.siaes.application.useCase.inventory.part.ProcessStockOperationUseCase;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateStatusServiceOrderUseCaseTest {

    @Mock
    private ServiceOrderGateway gateway;

    @Mock
    private HelperUseCase helperUseCase;



    @InjectMocks
    private UpdateStatusServiceOrderUseCase useCase;

    @Test
    void shouldUpdateStatusSuccessfully() {
        // Arrange
        UUID id = UUID.randomUUID();
        ServiceOrderStatus currentStatus = ServiceOrderStatus.AGUARDANDO_APROVACAO;
        ServiceOrderStatus newStatus = ServiceOrderStatus.APROVADO_CLIENTE;

        ServiceOrderDomain serviceOrder = mock(ServiceOrderDomain.class);
        when(serviceOrder.getStatus()).thenReturn(currentStatus);

        // if possible
        UserDomain user = mock(UserDomain.class);
        when(user.getRole()).thenReturn("ADMIN");
        when(helperUseCase.carregarUsuarioEximioJWTDomain()).thenReturn(user);

        when(gateway.findByIdDomain(id)).thenReturn(serviceOrder);
        when(gateway.loadStockItems(id)).thenReturn(Collections.emptyList());

        ServiceOrderResponse expectedResponse = mock(ServiceOrderResponse.class);
        when(gateway.findByIdResponseForce(id)).thenReturn(expectedResponse);

        // Act
        ServiceOrderResponse result = useCase.execute(id, newStatus);

        // Assert
        assertNotNull(result);
        verify(serviceOrder).updateStatus(newStatus);
        verify(gateway).updateStatus(serviceOrder);
    }
}
