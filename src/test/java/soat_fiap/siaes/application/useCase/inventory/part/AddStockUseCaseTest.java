package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.shared.DomainEventPublisher;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddStockUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @Mock
    private DomainEventPublisher eventPublisher;

    @InjectMocks
    private AddStockUseCase addStockUseCase;

    @Test
    void execute__should_throw_when_quantity_zero_or_less() {
        UUID id = UUID.randomUUID();

        assertThatThrownBy(() -> addStockUseCase.execute(id,  0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Quantidade deve ser maior que zero");

        verifyNoInteractions(partGateway, eventPublisher);
    }

    @Test
    void execute__should_throw_not_found_when_part_not_exists() {
        UUID id = UUID.randomUUID();
        when(partGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> addStockUseCase.execute(id,10))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("ID da peça não encontrada");

        verify(partGateway).findById(id);
        verify(partGateway, never()).save(any());
        verifyNoInteractions(eventPublisher);
    }

    @Test
    void execute__should_add_stock_save_publish_events_and_clear() {
        UUID id = UUID.randomUUID();

        Part part = new Part(id);
        part.updatePartData(
                "Filtro de Óleo",
                BigDecimal.valueOf(25.90),
                UnitMeasure.UNIT,
                10,
                0,
                5,
                "EAN123",
                "Bosch"
        );

        when(partGateway.findById(id)).thenReturn(Optional.of(part));
        when(partGateway.save(part)).thenReturn(part);

        Part result = addStockUseCase.execute(id, 5);

        assertThat(result).isSameAs(part);
        assertThat(part.getQuantity()).isEqualTo(15);

        verify(partGateway).findById(id);
        verify(partGateway).save(part);
        verify(eventPublisher).publishAll(any());
    }
}
