package soat_fiap.siaes.application.useCase.inventory.supply;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DeleteSupplyUseCaseTest {

    @Mock
    private SupplyGateway supplyGateway;

    @InjectMocks
    private DeleteSupplyUseCase deleteSupplyUseCase;

    @Test
    void execute_shouldDeleteWhenIdExists() {

        UUID id = UUID.randomUUID();
        when(supplyGateway.existsById(id)).thenReturn(true);

        deleteSupplyUseCase.execute(id);

        verify(supplyGateway, times(1)).existsById(id);
        verify(supplyGateway, times(1)).deleteById(id);
    }

    @Test
    void execute_shouldThrowNotFoundExceptionWhenIdDoesNotExist() {

        UUID id = UUID.randomUUID();
        when(supplyGateway.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> deleteSupplyUseCase.execute(id))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Insumo não encontrado com ID: " + id);

        verify(supplyGateway, never()).deleteById(any());
    }
}
