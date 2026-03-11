package soat_fiap.siaes.application.gateways.inventory.part;

import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.model.StockMovement;

import java.util.UUID;

public interface ProcessStockOperation {

    StockMovement execute(UUID partId, MovementType movementType, int quantity);
}
