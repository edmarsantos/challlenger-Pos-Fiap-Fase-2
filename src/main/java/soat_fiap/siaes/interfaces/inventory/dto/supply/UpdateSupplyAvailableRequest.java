package soat_fiap.siaes.interfaces.inventory.dto.supply;

import jakarta.validation.constraints.NotNull;

public record UpdateSupplyAvailableRequest(@NotNull  Boolean available) {
}
