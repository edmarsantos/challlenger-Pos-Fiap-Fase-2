package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class GetPartByIdUseCase {

    private final PartGateway partGateway;

    public GetPartByIdUseCase(PartGateway partGateway) {
        this.partGateway = partGateway;
    }

    public Part execute(UUID id) {
        return partGateway.findById(id)
                .orElseThrow(() -> new NotFoundException("Peça não encontrada: " + id));
    }

}
