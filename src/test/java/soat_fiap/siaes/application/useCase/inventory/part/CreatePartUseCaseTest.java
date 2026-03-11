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

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreatePartUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private CreatePartUseCase createPartUseCase;

    @Test
    void execute__should_throw_when_ean_already_exists() {
        Part part = new Part("Filtro", BigDecimal.TEN, UnitMeasure.UNIT, 10, 0, "123", "Bosch", 5);

        when(partGateway.existsByEan(anyString())).thenReturn(true);

        assertThatThrownBy(() -> createPartUseCase.execute(part))
                .isInstanceOf(IllegalArgumentException.class);

        verify(partGateway, never()).save(any());
    }

    @Test
    void execute__should_save_when_ean_not_exists() {
        Part part = new Part("Filtro", BigDecimal.TEN, UnitMeasure.UNIT, 10, 0, "123", "Bosch", 5);

        when(partGateway.existsByEan("123")).thenReturn(false);
        when(partGateway.save(part)).thenReturn(part);

        Part result = createPartUseCase.execute(part);

        assertThat(result).isNotNull();
        verify(partGateway).save(part);
    }
}

