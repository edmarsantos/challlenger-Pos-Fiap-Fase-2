package soat_fiap.siaes.interfaces.inventory.dto.supply;

import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;

import java.math.BigDecimal;

public record SupplyResponse(
        String id,
        String name,
        BigDecimal unitPrice,
        UnitMeasure unitMeasure,
        String supplier,
        Boolean available
) {
    public SupplyResponse(Supply supply) {
        this(supply.getIdAsString(), supply.getName(), supply.getUnitPrice(),
                supply.getUnitMeasure(), supply.getSupplier(), supply.getAvailable());
    }
}
