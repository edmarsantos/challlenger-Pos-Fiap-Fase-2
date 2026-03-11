package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListBelowMinimumStockUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private ListBelowMinimumStockUseCase listBelowMinimumStockUseCase;

    @Test
    void execute__should_return_parts_below_minimum_stock() {
        Part part1 = new Part(
                "Filtro de Óleo",
                BigDecimal.TEN,
                UnitMeasure.UNIT,
                2,
                0,
                "EAN1",
                "Bosch",
                5
        );

        Part part2 = new Part(
                "Correia Dentada",
                BigDecimal.valueOf(50),
                UnitMeasure.UNIT,
                1,
                0,
                "EAN2",
                "Gates",
                3
        );

        List<Part> parts = List.of(part1, part2);

        when(partGateway.findPartsBelowMinimumStock()).thenReturn(parts);

        List<Part> result = listBelowMinimumStockUseCase.execute();

        assertThat(result)
                .hasSize(2)
                .containsExactly(part1, part2);

        verify(partGateway).findPartsBelowMinimumStock();
        verifyNoMoreInteractions(partGateway);
    }

    @Test
    void execute__should_return_empty_list_when_no_parts_below_minimum() {
        when(partGateway.findPartsBelowMinimumStock()).thenReturn(List.of());

        List<Part> result = listBelowMinimumStockUseCase.execute();

        assertThat(result).isEmpty();

        verify(partGateway).findPartsBelowMinimumStock();
        verifyNoMoreInteractions(partGateway);
    }

}
