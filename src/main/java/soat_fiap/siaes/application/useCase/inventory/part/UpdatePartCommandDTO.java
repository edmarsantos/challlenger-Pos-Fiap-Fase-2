package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import java.math.BigDecimal;

public record UpdatePartCommandDTO(
        String name,
        BigDecimal unitPrice,
        UnitMeasure unitMeasure,
        Integer quantity,
        Integer reservedQuantity,
        Integer minimumStockQuantity,
        String ean,
        String manufacturer
) {
}
