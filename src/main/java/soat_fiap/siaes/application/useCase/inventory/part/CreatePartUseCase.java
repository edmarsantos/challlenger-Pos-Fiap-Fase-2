package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;

public class CreatePartUseCase {

    private final PartGateway partGateway;

    public CreatePartUseCase(PartGateway partGateway) {
        this.partGateway = partGateway;
    }

    public Part execute(Part part) {
        if (partGateway.existsByEan(part.getEan())) {
            throw new IllegalArgumentException("EAN já existe: " + part.getEan());
        }
        return partGateway.save(part);
    }
}
