package soat_fiap.siaes.application.useCase.inventory.part;

import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.part.ProcessStockOperation;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.NotFoundException;

import java.math.BigDecimal;
import java.util.UUID;

public class ProcessStockOperationUseCase implements ProcessStockOperation {

    private final PartGateway partGateway;
    private final StockMovementGateway stockMovementGateway;

    public ProcessStockOperationUseCase(PartGateway partGateway,
                                        StockMovementGateway stockMovementGateway) {
        this.partGateway = partGateway;
        this.stockMovementGateway = stockMovementGateway;
    }

    @Override
    public StockMovement execute(UUID partId, MovementType movementType, int quantity) {
        System.out.println("partId: " + partId);
        System.out.println("movementType: " + movementType);
        System.out.println("quantity: " + quantity);
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        Part part = partGateway.findById(partId)
                .orElseThrow(() -> new NotFoundException("Peça não encontrada"));

        int before = part.getQuantity();

        switch (movementType) {
            case ENTRADA -> part.addStock(quantity);
            case SAIDA_OS -> part.reserveStock(quantity);
            case DEVOLUCAO_OS -> part.cancelReservation(quantity);
            case AJUSTE -> part.confirmReservation(quantity);
            default -> throw new IllegalArgumentException("Tipo de movimento inválido");
        }

        partGateway.save(part);

        int after = part.getQuantity();
        BigDecimal unitPrice = part.getUnitPrice();
        UUID orderId = null;

        StockMovement movement = new StockMovement(
                part.getId(),
                movementType,
                quantity,
                before,
                after,
                unitPrice,
                orderId
        );

        return stockMovementGateway.save(movement);
    }

}
