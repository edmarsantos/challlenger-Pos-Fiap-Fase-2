package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetPartByIdUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private GetPartByIdUseCase getPartByIdUseCase;

    @Test
    void execute__should_return_part_when_found() {
        UUID id = UUID.randomUUID();
        Part part = mock(Part.class);

        when(partGateway.findById(id)).thenReturn(Optional.of(part));

        Part result = getPartByIdUseCase.execute(id);

        assertThat(result).isSameAs(part);
        verify(partGateway).findById(id);
    }

    @Test
    void execute__should_throw_not_found_when_not_exists() {

        UUID id = UUID.randomUUID();
        when(partGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> getPartByIdUseCase.execute(id))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Peça não encontrada");

        verify(partGateway).findById(id);
    }

}

