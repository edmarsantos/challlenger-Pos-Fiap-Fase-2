package soat_fiap.siaes.application.useCase.inventory.supply;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListSupplyUseCaseTest {

    @Mock
    private SupplyGateway supplyGateway;

    @InjectMocks
    private ListSupplyUseCase listSupplyUseCase;

    @Test
    void execute_shouldReturnPagedSupplies() {

        PaginationRequest request = new PaginationRequest(0, 10, "name", "ASC");

        List<Supply> supplyList = List.of(
                new Supply("Graxa", BigDecimal.TEN, UnitMeasure.UNIT, "Texaco", true),
                new Supply("Estopa", BigDecimal.valueOf(5), UnitMeasure.UNIT, "LimpaTudo", true)
        );

        PageResponse<Supply> expectedResponse = new PageResponse<>(
                supplyList,
                0,
                10,
                2L,
                1
        );

        when(supplyGateway.findAll(request)).thenReturn(expectedResponse);
        PageResponse<Supply> result = listSupplyUseCase.execute(request);

        assertThat(result).isNotNull();
        assertThat(result.content()).hasSize(2);
        assertThat(result.totalElements()).isEqualTo(2L);
        assertThat(result.content().getFirst().getName()).isEqualTo("Graxa");

        verify(supplyGateway, times(1)).findAll(request);
    }

}
