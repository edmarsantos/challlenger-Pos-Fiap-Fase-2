package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;

import java.util.List;

public class ListBelowMinimumStockUseCase {

    private final PartGateway partGateway;

    public ListBelowMinimumStockUseCase(PartGateway partGateway) {
        this.partGateway = partGateway;
    }

    public List<Part> execute() {
        return partGateway.findPartsBelowMinimumStock();
    }
}
