package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

public class ListPartsUseCase {

    private final PartGateway partGateway;

    public ListPartsUseCase(PartGateway partGateway) {
        this.partGateway = partGateway;
    }

    public PageResponse<Part> execute(PaginationRequest request) {return partGateway.findAll(request);
    }

}
