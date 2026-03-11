package soat_fiap.siaes.application.useCase.inventory.supply;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateSupplyUseCaseTest {

    @Mock
    private SupplyGateway supplyGateway;

    @InjectMocks
    private CreateSupplyUseCase createSupplyUseCase;

    @Test
    void execute_shouldCreateSupplySuccessfully() {

        String name = "Óleo 5W30";
        BigDecimal unitPrice = new BigDecimal("45.50");
        UnitMeasure unitMeasure = UnitMeasure.LT;
        String supplier = "Lubrax";
        Boolean available = true;

        when(supplyGateway.save(any(Supply.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Supply result = createSupplyUseCase.execute(name, unitPrice, unitMeasure, supplier, available);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo(name);
        assertThat(result.getUnitPrice()).isEqualTo(unitPrice);
        assertThat(result.getUnitMeasure()).isEqualTo(unitMeasure);
        assertThat(result.getSupplier()).isEqualTo(supplier);
        assertThat(result.getAvailable()).isTrue();

        verify(supplyGateway, times(1)).save(any(Supply.class));
    }

    @Test
    void execute_shouldCreateUnavailableSupply() {

        when(supplyGateway.save(any(Supply.class))).thenAnswer(invocation -> invocation.getArgument(0));
        Supply result = createSupplyUseCase.execute("Filtro", BigDecimal.TEN, UnitMeasure.UNIT, "Bosch", false);

        assertThat(result.getAvailable()).isFalse();
        verify(supplyGateway).save(any(Supply.class));
    }

}