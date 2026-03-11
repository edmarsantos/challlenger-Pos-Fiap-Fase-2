package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.shared.DomainEventPublisher;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdjustStockUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @Mock
    private DomainEventPublisher eventPublisher;

    @InjectMocks
    private AdjustStockUseCase adjustStockUseCase;

    @Test
    void execute__should_throw_not_found_when_part_not_exists() {
        UUID id = UUID.randomUUID();
        when(partGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> adjustStockUseCase.execute(id,10))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Id da peça não encontrada");

        verify(partGateway).findById(id);
        verifyNoInteractions(eventPublisher);
    }

    @Test
    void execute__should_adjust_stock_positive_and_publish_entrada_event() {
        UUID id = UUID.randomUUID();

        Part part = new Part(id);
        part.updatePartData(
                "Filtro",
                BigDecimal.TEN,
                UnitMeasure.UNIT,
                10,
                0,
                5,
                "EAN",
                "Bosch"
        );

        when(partGateway.findById(id)).thenReturn(Optional.of(part));
        when(partGateway.save(part)).thenReturn(part);

        Part result = adjustStockUseCase.execute(id, 5);

        assertThat(result.getQuantity()).isEqualTo(15);

        verify(partGateway).save(part);
        verify(eventPublisher).publishAll(anyList());

        List<Object> publishedEvents = (List<Object>) capturePublishedEvents();

        StockMovementEvent event = (StockMovementEvent) publishedEvents.get(0);

        assertThat(event.movementType()).isEqualTo(MovementType.ENTRADA);
        assertThat(event.quantity()).isEqualTo(5);
    }

    @Test
    void execute__should_adjust_stock_negative_and_publish_saida_event() {
        UUID id = UUID.randomUUID();

        Part part = new Part(id);
        part.updatePartData(
                "Filtro",
                BigDecimal.TEN,
                UnitMeasure.UNIT,
                10,
                0,
                5,
                "EAN",
                "Bosch"
        );

        when(partGateway.findById(id)).thenReturn(Optional.of(part));
        when(partGateway.save(part)).thenReturn(part);

        Part result = adjustStockUseCase.execute(id, -3);

        assertThat(result.getQuantity()).isEqualTo(7);

        verify(partGateway).save(part);
        verify(eventPublisher).publishAll(anyList());
    }


    private List<Object> capturePublishedEvents() {

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<Object>> captor = ArgumentCaptor.forClass(List.class);

        verify(eventPublisher).publishAll(captor.capture());
        return captor.getValue();
    }

}
