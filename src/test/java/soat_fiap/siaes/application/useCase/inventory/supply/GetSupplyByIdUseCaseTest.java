package soat_fiap.siaes.application.useCase.inventory.supply;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetSupplyByIdUseCaseTest {

    @Mock
    private SupplyGateway supplyGateway;

    @InjectMocks
    private GetSupplyByIdUseCase getSupplyByIdUseCase;

    @Test
    void execute_shouldReturnSupplyWhenIdExists() {

        UUID id = UUID.randomUUID();
        Supply expectedSupply = new Supply("Graxa", BigDecimal.TEN, UnitMeasure.UNIT, "Texaco", true);

        when(supplyGateway.findById(id)).thenReturn(Optional.of(expectedSupply));

        Supply result = getSupplyByIdUseCase.execute(id);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Graxa");
        assertThat(result).isSameAs(expectedSupply);

        verify(supplyGateway, times(1)).findById(id);
    }

    @Test
    void execute_shouldThrowNotFoundExceptionWhenIdDoesNotExist() {

        UUID id = UUID.randomUUID();
        when(supplyGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> getSupplyByIdUseCase.execute(id))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Insumo não encontrado com ID: " + id);

        verify(supplyGateway, times(1)).findById(id);
    }

}
