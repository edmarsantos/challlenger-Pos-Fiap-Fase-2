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
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateSupplyAvailableUseCaseTest {

    @Mock
    private SupplyGateway supplyGateway;

    @InjectMocks
    private UpdateSupplyAvailableUseCase updateSupplyAvailableUseCase;

    @Test
    void execute_shouldThrowExceptionWhenAvailableIsNull() {
        UUID id = UUID.randomUUID();

        assertThatThrownBy(() -> updateSupplyAvailableUseCase.execute(id, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Disponibilidade deve ser informada");

        verifyNoInteractions(supplyGateway);
    }

    @Test
    void execute_shouldThrowExceptionWhenSupplyNotFound() {
        UUID id = UUID.randomUUID();
        when(supplyGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> updateSupplyAvailableUseCase.execute(id, true))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("Supply não encontrado com id: " + id);

        verify(supplyGateway, never()).save(any());
    }

    @Test
    void execute_shouldUpdateAvailabilitySuccessfully() {

        UUID id = UUID.randomUUID();
        Supply existingSupply = new Supply("Óleo", BigDecimal.TEN, UnitMeasure.LT, "Fornecedor", true);

        when(supplyGateway.findById(id)).thenReturn(Optional.of(existingSupply));
        when(supplyGateway.save(any(Supply.class))).thenAnswer(i -> i.getArgument(0));

        Supply result = updateSupplyAvailableUseCase.execute(id, false);

        assertThat(result).isNotNull();
        assertThat(result.getAvailable()).isFalse();

        verify(supplyGateway).findById(id);
        verify(supplyGateway).save(existingSupply);
    }

}

