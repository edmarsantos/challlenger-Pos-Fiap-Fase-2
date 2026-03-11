package soat_fiap.siaes.domain.inventory.events.part;

import soat_fiap.siaes.domain.inventory.enums.StockOperation;

import java.util.List;
import java.util.UUID;

public record UpdateStockEvent(
        UUID orderId,
        StockOperation stockOperation,
        List<OrderStockItem> items

) {
    public record OrderStockItem(UUID partId, int quantity) {}
}
