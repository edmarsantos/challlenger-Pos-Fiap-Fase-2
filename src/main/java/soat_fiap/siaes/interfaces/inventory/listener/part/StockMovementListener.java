package soat_fiap.siaes.interfaces.inventory.listener.part;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.RegisterStockMovementUseCase;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;

@Component
@RequiredArgsConstructor
public class StockMovementListener {

    private final RegisterStockMovementUseCase registerStockMovementUseCase;

    @EventListener
    public void onStockMovement(StockMovementEvent event) {
        registerStockMovementUseCase.execute(event);
    }
}
