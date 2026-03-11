package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class DeleteSupplyUseCase {

    private final SupplyGateway supplyGateway;

    public DeleteSupplyUseCase(SupplyGateway supplyGateway) {
        this.supplyGateway = supplyGateway;
    }

    public void execute(UUID id) {
        if (!supplyGateway.existsById(id)) {
            throw new NotFoundException("Insumo não encontrado com ID: " + id.toString());
        }
        supplyGateway.deleteById(id);
    }
}
