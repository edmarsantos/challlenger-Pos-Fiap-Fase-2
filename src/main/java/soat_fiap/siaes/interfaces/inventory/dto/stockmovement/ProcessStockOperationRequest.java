package soat_fiap.siaes.interfaces.inventory.dto.stockmovement;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;


public record ProcessStockOperationRequest(
        @NotNull StockOperation operation,
        @NotNull @Positive Integer quantity
         ) {}


