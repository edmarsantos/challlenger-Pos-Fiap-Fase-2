package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class UpdateSupplyUseCase {

    private final SupplyGateway supplyGateway;

    public UpdateSupplyUseCase(SupplyGateway supplyGateway) {
        this.supplyGateway = supplyGateway;
    }

    public Supply execute(UUID id, UpdateSupplyCommandDTO request) {
        Supply existing = supplyGateway.findById(id)
                .orElseThrow(() -> new NotFoundException("Insumo não encontrado com ID: " + id.toString()));

        existing.setName(request.name());
        existing.setUnitPrice(request.unitPrice());
        existing.setUnitMeasure(request.unitMeasure());
        existing.setSupplier(request.supplier());
        existing.setAvailability(request.available());

        return supplyGateway.save(existing);
    }
}
