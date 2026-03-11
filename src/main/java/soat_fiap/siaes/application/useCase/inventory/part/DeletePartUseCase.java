package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class DeletePartUseCase {

    private final PartGateway partGateway;

    public DeletePartUseCase(PartGateway partGateway) {
        this.partGateway = partGateway;
    }

    public void execute(UUID id) {
        if (!partGateway.existsById(id)) {
            throw new NotFoundException("Peça não encontrada: " + id);
        }
        partGateway.deleteById(id);
    }

}
