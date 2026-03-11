package soat_fiap.siaes.application.useCase.inventory.stockmovement;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.StockMovement;

import java.math.BigDecimal;
import java.util.UUID;

public class RegisterStockMovementUseCase {

    private final StockMovementGateway stockMovementGateway;
    private final PartGateway partGateway;

    public RegisterStockMovementUseCase(
            StockMovementGateway stockMovementGateway,
            PartGateway partGateway
    ) {
        this.stockMovementGateway = stockMovementGateway;
        this.partGateway = partGateway;
    }

    public StockMovement execute(StockMovementEvent event) {

        Part part = partGateway.findById(event.id())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Peça não encontrada para movimentação de estoque. Com ID=" + event.id()
                ));

        BigDecimal unitPrice = part.getUnitPrice() != null ? part.getUnitPrice() : BigDecimal.ZERO;


        UUID orderId = null;

        StockMovement movement = new StockMovement(
                event.id(),
                event.movementType(),
                event.quantity(),
                event.balanceBefore(),
                event.balanceAfter(),
                unitPrice,
                orderId
        );

        return stockMovementGateway.save(movement);
    }
}
