package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdatePartUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private UpdatePartUseCase updatePartUseCase;

    @Test
    void execute__should_throw_when_ean_already_exists_for_other_part() {

        UUID id = UUID.randomUUID();
        UpdatePartCommandDTO cmd = new UpdatePartCommandDTO(
                "nome", BigDecimal.TEN, UnitMeasure.UNIT,
                10, 0, 2, "EAN123", "fab"
        );

        when(partGateway.existsByEanAndIdNot("EAN123", id)).thenReturn(true);


        assertThatThrownBy(() -> updatePartUseCase.execute(id, cmd))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("EAN já existe: EAN123");

        verify(partGateway).existsByEanAndIdNot("EAN123", id);
        verify(partGateway, never()).findById(any());
        verify(partGateway, never()).save(any());
    }

    @Test
    void execute__should_throw_not_found_when_part_does_not_exist() {

        UUID id = UUID.randomUUID();
        UpdatePartCommandDTO cmd = new UpdatePartCommandDTO(
                "nome", BigDecimal.TEN, UnitMeasure.UNIT,
                10, 0, 2, "EAN123", "fab"
        );

        when(partGateway.existsByEanAndIdNot("EAN123", id)).thenReturn(false);
        when(partGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> updatePartUseCase.execute(id, cmd))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Peça não encontrada com ID: " + id);

        verify(partGateway).findById(id);
        verify(partGateway, never()).save(any());
    }

    @Test
    void execute__should_update_and_save_when_successful() {

        UUID id = UUID.randomUUID();
        UpdatePartCommandDTO cmd = new UpdatePartCommandDTO(
                "Nome Novo", BigDecimal.valueOf(50), UnitMeasure.UNIT,
                20, 2, 5, "EAN_NOVO", "Fabricante Novo"
        );

        Part existingPart = new Part(id);
        existingPart.updatePartData("Antigo", BigDecimal.ONE, UnitMeasure.UNIT, 1, 0, 1, "EAN_VELHO", "Fab");

        when(partGateway.existsByEanAndIdNot(anyString(), any(UUID.class))).thenReturn(false);
        when(partGateway.findById(id)).thenReturn(Optional.of(existingPart));
        when(partGateway.save(any(Part.class))).thenAnswer(i -> i.getArgument(0));

        Part result = updatePartUseCase.execute(id, cmd);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Nome Novo");
        assertThat(result.getEan()).isEqualTo("EAN_NOVO");
        assertThat(result.getQuantity()).isEqualTo(20);

        InOrder inOrder = inOrder(partGateway);
        inOrder.verify(partGateway).existsByEanAndIdNot("EAN_NOVO", id);
        inOrder.verify(partGateway).findById(id);
        inOrder.verify(partGateway).save(existingPart);

        verifyNoMoreInteractions(partGateway);
    }
}
