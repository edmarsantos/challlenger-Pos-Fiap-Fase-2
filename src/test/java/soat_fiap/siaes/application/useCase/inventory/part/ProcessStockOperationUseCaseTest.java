package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProcessStockOperationUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @Mock
    private StockMovementGateway stockMovementGateway;

    @InjectMocks
    private ProcessStockOperationUseCase processStockOperationUseCase;


    private Part createPart(UUID id, int quantity) {
        Part part = new Part(id);
        part.updatePartData("Peça Teste", BigDecimal.TEN, UnitMeasure.UNIT, quantity, 0, 5, "123", "Marca");
        return part;
    }

    @Test
    void execute__should_throw_when_quantity_is_invalid() {
        UUID id = UUID.randomUUID();

        assertThatThrownBy(() -> processStockOperationUseCase.execute(id, MovementType.ENTRADA, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Quantidade deve ser maior que zero");

        verifyNoInteractions(partGateway, stockMovementGateway);
    }

    @Test
    void execute__should_throw_not_found_when_part_missing() {
        UUID id = UUID.randomUUID();
        when(partGateway.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> processStockOperationUseCase.execute(id, MovementType.ENTRADA, 10))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Peça não encontrada");

        verify(stockMovementGateway, never()).save(any());
    }

    @Test
    void execute__should_process_entrada_successfully() {

        UUID id = UUID.randomUUID();
        Part part = createPart(id, 10);

        when(partGateway.findById(id)).thenReturn(Optional.of(part));
        when(stockMovementGateway.save(any(StockMovement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        StockMovement result = processStockOperationUseCase.execute(id, MovementType.ENTRADA, 5);

        assertThat(result.getBalanceBefore()).isEqualTo(10);
        assertThat(result.getBalanceAfter()).isEqualTo(15);
        assertThat(result.getType()).isEqualTo(MovementType.ENTRADA);
        assertThat(result.getQuantity()).isEqualTo(5);

        verify(partGateway).save(part);
        verify(stockMovementGateway).save(any(StockMovement.class));
    }


}
