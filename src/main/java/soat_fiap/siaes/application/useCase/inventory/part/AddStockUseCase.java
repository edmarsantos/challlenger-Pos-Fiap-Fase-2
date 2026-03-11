package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.shared.DomainEventPublisher;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class AddStockUseCase {

    private final PartGateway partGateway;
    private final DomainEventPublisher eventPublisher;

    public AddStockUseCase(PartGateway partGateway, DomainEventPublisher eventPublisher) {
        this.partGateway = partGateway;
        this.eventPublisher = eventPublisher;
    }

    public Part execute(UUID id, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        Part part = partGateway.findById(id)
                .orElseThrow(() -> new NotFoundException("ID da peça não encontrada: " + id));

        part.addStock(quantity);

        Part saved = partGateway.save(part);

        eventPublisher.publishAll(part.getDomainEvents());
        part.clearDomainEvents();

        return saved;
    }
}
