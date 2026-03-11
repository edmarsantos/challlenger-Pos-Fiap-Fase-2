package soat_fiap.siaes.application.useCase.inventory.item;

import soat_fiap.siaes.application.gateways.inventory.item.ItemGateway;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.shared.NotFoundException;

import java.util.UUID;

public class ProcessItemStockOperationUseCase {

    private final ItemGateway itemGateway;

    public ProcessItemStockOperationUseCase(ItemGateway itemGateway) {
        this.itemGateway = itemGateway;
    }

    public Item execute(UUID id, StockOperation operation, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        Item item = itemGateway.findById(id)
                .orElseThrow(() -> new NotFoundException("Item não encontrado: " + id));

        item.handleStockOperation(operation, quantity);

        return itemGateway.save(item);
    }
}
