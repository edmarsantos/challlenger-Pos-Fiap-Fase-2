package soat_fiap.siaes.interfaces.inventory.dto.part;

import jakarta.validation.constraints.NotNull;

public record AdjustStockRequest(@NotNull Integer adjustment) {
}
