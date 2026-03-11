package soat_fiap.siaes.interfaces.inventory.dto.supply;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import soat_fiap.siaes.application.useCase.inventory.supply.UpdateSupplyCommandDTO;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import java.math.BigDecimal;

public record UpdateSupplyRequest(
        @NotBlank String name,
        @NotNull @Positive BigDecimal unitPrice,
        @NotNull UnitMeasure unitMeasure,
        @NotBlank String supplier,
        @NotNull Boolean available
) {
    public UpdateSupplyCommandDTO toCommand() {
        return new UpdateSupplyCommandDTO(
                name,
                unitPrice,
                unitMeasure,
                supplier,
                available
        );
    }
}
