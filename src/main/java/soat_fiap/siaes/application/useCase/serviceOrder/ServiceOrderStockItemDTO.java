package soat_fiap.siaes.application.useCase.serviceOrder;

import java.util.UUID;

public record ServiceOrderStockItemDTO(
        UUID partId,
        Integer quantity
) {}