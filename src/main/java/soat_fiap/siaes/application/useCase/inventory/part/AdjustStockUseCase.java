package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.shared.DomainEventPublisher;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.List;
import java.util.UUID;

public class AdjustStockUseCase {

    private final PartGateway partRepository;
    private final DomainEventPublisher eventPublisher;

    public AdjustStockUseCase(PartGateway partRepository, DomainEventPublisher eventPublisher) {
        this.partRepository = partRepository;
        this.eventPublisher = eventPublisher;
    }

    public Part execute(UUID id, int adjustment) {
        Part part = partRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id da peça não encontrada: " + id));

        part.adjustStock(adjustment);
        Part saved = partRepository.save(part);

        MovementType type = adjustment >= 0
                ? MovementType.ENTRADA
                : MovementType.SAIDA_OS;

        eventPublisher.publishAll(List.of(
                new StockMovementEvent(saved, type, Math.abs(adjustment))
        ));

        return saved;
    }
}
