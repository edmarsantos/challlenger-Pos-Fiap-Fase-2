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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateSupplyUseCaseTest {

    @Mock
    private SupplyGateway supplyGateway;

    @InjectMocks
    private UpdateSupplyUseCase updateSupplyUseCase;

    @Test
    void execute_shouldThrowNotFoundException_whenIdDoesNotExist() {

        UUID id = UUID.randomUUID();
        UpdateSupplyCommandDTO request = new UpdateSupplyCommandDTO("Novo Nome", BigDecimal.TEN, UnitMeasure.UNIT, "Novo Fornecedor", true);

        when(supplyGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> updateSupplyUseCase.execute(id, request))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Insumo não encontrado com ID: " + id);

        verify(supplyGateway, never()).save(any());
    }

    @Test
    void execute_shouldUpdateSupplySuccessfully() {

        UUID id = UUID.randomUUID();
        UpdateSupplyCommandDTO request = new UpdateSupplyCommandDTO(
                "Graxa Especial",
                new BigDecimal("85.00"),
                UnitMeasure.UNIT,
                "Shell",
                false
        );

        Supply existingSupply = new Supply("Graxa Comum", BigDecimal.TEN, UnitMeasure.UNIT, "Genérico", true);

        when(supplyGateway.findById(id)).thenReturn(Optional.of(existingSupply));
        when(supplyGateway.save(any(Supply.class))).thenAnswer(i -> i.getArgument(0));

        Supply result = updateSupplyUseCase.execute(id, request);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Graxa Especial");
        assertThat(result.getUnitPrice()).isEqualTo(new BigDecimal("85.00"));
        assertThat(result.getUnitMeasure()).isEqualTo(UnitMeasure.UNIT);
        assertThat(result.getSupplier()).isEqualTo("Shell");
        assertThat(result.getAvailable()).isFalse();

        verify(supplyGateway, times(1)).findById(id);
        verify(supplyGateway, times(1)).save(existingSupply);
    }

}
