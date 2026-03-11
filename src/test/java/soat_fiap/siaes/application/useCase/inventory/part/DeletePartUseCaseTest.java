package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeletePartUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private DeletePartUseCase deletePartUseCase;

    @Test
    void execute__should_throw_not_found_when_not_exists() {
        UUID id = UUID.randomUUID();
        when(partGateway.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> deletePartUseCase.execute(id))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Peça não encontrada");

        verify(partGateway).existsById(id);
        verify(partGateway, never()).deleteById(any());
    }

    @Test
    void execute__should_delete_when_exists() {
        UUID id = UUID.randomUUID();
        when(partGateway.existsById(id)).thenReturn(true);

        deletePartUseCase.execute(id);

        verify(partGateway).existsById(id);
        verify(partGateway).deleteById(id);
        verifyNoMoreInteractions(partGateway);
    }
}

