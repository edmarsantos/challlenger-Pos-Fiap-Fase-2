package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.model.Supply;

import java.util.UUID;

public class UpdateSupplyAvailableUseCase {

    private final SupplyGateway supplyGateway;

    public UpdateSupplyAvailableUseCase(SupplyGateway supplyGateway) {
        this.supplyGateway = supplyGateway;
    }

    public Supply execute(UUID supplyId, Boolean available) {
        if (available == null) {
            throw new IllegalArgumentException("Disponibilidade deve ser informada");
        }

        Supply supply = supplyGateway.findById(supplyId)
                .orElseThrow(() -> new java.util.NoSuchElementException("Supply não encontrado com id: " + supplyId));

        supply.setAvailability(available);

        return supplyGateway.save(supply);
    }
}
