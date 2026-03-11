package soat_fiap.siaes.application.useCase.inventory.part;


import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;


public class UpdatePartUseCase {

    private final PartGateway partGateway;

    public UpdatePartUseCase(PartGateway partGateway) {
        this.partGateway = partGateway;
    }

    public Part execute(UUID id, UpdatePartCommandDTO command) {

        if (partGateway.existsByEanAndIdNot(command.ean(), id)) {
            throw new IllegalArgumentException("EAN já existe: " + command.ean());
        }

        Part existing = partGateway.findById(id)
                .orElseThrow(() -> new NotFoundException("Peça não encontrada com ID: " + id));

        existing.updatePartData(
                command.name(),
                command.unitPrice(),
                command.unitMeasure(),
                command.quantity(),
                command.reservedQuantity(),
                command.minimumStockQuantity(),
                command.ean(),
                command.manufacturer()
        );

        return partGateway.save(existing);
    }

}
