package soat_fiap.siaes.application.useCase.inventory.item;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.item.ItemGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.Supply;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetItemByIdUseCaseTest {

    @Mock
    private ItemGateway itemGateway;

    @InjectMocks
    private GetItemByIdUseCase getItemByIdUseCase;

    @Test
    void execute_shouldReturnPartWhenIdExists() {

        UUID id = UUID.randomUUID();
        Part expectedPart = new Part(id);
        expectedPart.updatePartData("Filtro", BigDecimal.TEN, UnitMeasure.UNIT, 10, 0, 5, "EAN", "Bosch");

        when(itemGateway.findById(id)).thenReturn(Optional.of(expectedPart));

        Item result = getItemByIdUseCase.execute(id);

        assertThat(result)
                .isNotNull()
                .isInstanceOf(Part.class)
                .isEqualTo(expectedPart);

        verify(itemGateway, times(1)).findById(id);
    }

    @Test
    void execute_shouldReturnSupplyWhenIdExists() {

        UUID id = UUID.randomUUID();
        Supply expectedSupply = new Supply("Óleo", BigDecimal.valueOf(30), UnitMeasure.LT, "Shell", true);

        when(itemGateway.findById(id)).thenReturn(Optional.of(expectedSupply));

        Item result = getItemByIdUseCase.execute(id);

        assertThat(result)
                .isNotNull()
                .isInstanceOf(Supply.class)
                .isEqualTo(expectedSupply);
    }

    @Test
    void execute_shouldThrowExceptionWhenItemDoesNotExist() {

        UUID id = UUID.randomUUID();
        when(itemGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> getItemByIdUseCase.execute(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Item não encontrado com ID: " + id);

        verify(itemGateway, times(1)).findById(id);
    }

}
