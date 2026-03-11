package soat_fiap.siaes.domain.inventory.events.part;

import java.util.UUID;

public record StockBelowMinimumEvent(UUID id, String name, Integer quantity, Integer minimumStockQuantity) {
}