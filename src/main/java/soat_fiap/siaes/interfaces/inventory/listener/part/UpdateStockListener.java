package soat_fiap.siaes.interfaces.inventory.listener.part;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.useCase.inventory.part.ProcessStockOperationUseCase;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.events.part.UpdateStockEvent;

@Component
public class UpdateStockListener {
    private final ProcessStockOperationUseCase processStockOperationUseCase;

    public UpdateStockListener(ProcessStockOperationUseCase processStockOperationUseCase
    ) {
        this.processStockOperationUseCase = processStockOperationUseCase;
    }

    @Transactional
    @EventListener
    public void handle(UpdateStockEvent event) {
        MovementType movementType = toMovementType(event.stockOperation());

        event.items().forEach(item ->
                processStockOperationUseCase.execute(
                        item.partId(),
                        movementType,
                        item.quantity()
                )
        );
    }

    private MovementType toMovementType(StockOperation operation) {
        return switch (operation) {
            case RESERVE_STOCK -> MovementType.SAIDA_OS;
            case CANCEL_RESERVATION -> MovementType.DEVOLUCAO_OS;
            case CONFIRM_RESERVATION -> MovementType.AJUSTE;
        };
    }

}
