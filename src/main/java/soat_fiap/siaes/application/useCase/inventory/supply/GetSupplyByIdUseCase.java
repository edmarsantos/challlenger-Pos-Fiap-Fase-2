package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class GetSupplyByIdUseCase {

    private final SupplyGateway supplyGateway;

    public GetSupplyByIdUseCase(SupplyGateway supplyGateway) {
        this.supplyGateway = supplyGateway;
    }

    public Supply execute(UUID id) {
        return supplyGateway.findById(id)
                .orElseThrow(() -> new NotFoundException("Insumo não encontrado com ID: " + id.toString()));
    }
}
