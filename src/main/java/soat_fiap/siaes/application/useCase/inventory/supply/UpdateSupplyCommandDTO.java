package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import java.math.BigDecimal;

public record UpdateSupplyCommandDTO(
    String name,
    BigDecimal unitPrice,
    UnitMeasure unitMeasure,
    String supplier,
    Boolean available
){}
