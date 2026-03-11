package soat_fiap.siaes.application.useCase.serviceOrder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.orderActivity.CreateOrderActivityUseCase;
import soat_fiap.siaes.application.useCase.user.FindByDocumentUseCase;
import soat_fiap.siaes.application.useCase.vehicle.FindByPlateVehicleUseCase;
import soat_fiap.siaes.application.validator.CreateServiceOrderValidator;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.CreateOrderActivityRequest;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderRequest;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateServiceOrderUseCaseTest {

    @Mock
    private ServiceOrderGateway gateway;

    @Mock
    private FindByDocumentUseCase findByDocumentUseCase;

    @Mock
    private FindByPlateVehicleUseCase findByPlateVehicleUseCase;

    @Mock
    private CreateOrderActivityUseCase createOrderActivityUseCase;

    @Mock
    private CreateServiceOrderValidator validator;

    @InjectMocks
    private CreateServiceOrderUseCase useCase;

    @Test
    void shouldCreateServiceOrderSuccessfully() {
        // Arrange

        String document = "12345678900";
        String plate = "ABC1234";

        ServiceOrderRequest request = new ServiceOrderRequest(
                plate,
                document,
                Collections.emptyList());

        UserDomain user = mock(UserDomain.class);
        when(user.getId()).thenReturn(UUID.randomUUID());

        VehicleResponse vehicle = mock(VehicleResponse.class);
        when(vehicle.id()).thenReturn(UUID.randomUUID());

        ServiceOrderDomain savedOrder = mock(ServiceOrderDomain.class);
        when(savedOrder.getId()).thenReturn(UUID.randomUUID());

        ServiceOrderResponse expectedResponse = mock(ServiceOrderResponse.class);

        when(findByDocumentUseCase.execute(document)).thenReturn(user);
        when(findByPlateVehicleUseCase.execute(plate)).thenReturn(vehicle);
        when(gateway.persist(any(ServiceOrderDomain.class))).thenReturn(savedOrder);
        when(gateway.findByIdResponseForce(savedOrder.getId())).thenReturn(expectedResponse);

        // Act
        ServiceOrderResponse result = useCase.execute(request);

        // Assert
        assertNotNull(result);
        assertEquals(expectedResponse, result);

        verify(validator).validate(request);
        verify(findByDocumentUseCase).execute(document);
        verify(findByPlateVehicleUseCase).execute(plate);
        verify(gateway).persist(any(ServiceOrderDomain.class));
        verify(createOrderActivityUseCase, times(request.orderActivities().size())).execute(any());
        verify(gateway).findByIdResponseForce(savedOrder.getId());
    }

    @Test
    void shouldCreateServiceOrderWithActivities() {
        // Arrange
        String document = "12345678900";
        String plate = "ABC1234";
        CreateOrderActivityRequest activity = new CreateOrderActivityRequest(UUID.randomUUID(),
                Collections.emptyList());

        ServiceOrderRequest request = new ServiceOrderRequest(
                plate,
                document,
                Collections.singletonList(activity));

        UserDomain user = mock(UserDomain.class);
        when(user.getId()).thenReturn(UUID.randomUUID());

        VehicleResponse vehicle = mock(VehicleResponse.class);
        when(vehicle.id()).thenReturn(UUID.randomUUID());

        ServiceOrderDomain savedOrder = mock(ServiceOrderDomain.class);
        when(savedOrder.getId()).thenReturn(UUID.randomUUID());

        ServiceOrderResponse expectedResponse = mock(ServiceOrderResponse.class);

        when(findByDocumentUseCase.execute(document)).thenReturn(user);
        when(findByPlateVehicleUseCase.execute(plate)).thenReturn(vehicle);
        when(gateway.persist(any(ServiceOrderDomain.class))).thenReturn(savedOrder);
        when(gateway.findByIdResponseForce(savedOrder.getId())).thenReturn(expectedResponse);

        // Act
        ServiceOrderResponse result = useCase.execute(request);

        // Assert
        assertNotNull(result);
        verify(createOrderActivityUseCase, times(1)).execute(any());
    }

    @Test
    void shouldPropagateExceptionWhenValidationFails() {
        // Arrange
        ServiceOrderRequest request = mock(ServiceOrderRequest.class);
        doThrow(new IllegalArgumentException("Validation error")).when(validator).validate(request);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(request));
        verify(gateway, never()).persist(any());
    }
}
