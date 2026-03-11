package soat_fiap.siaes.application.useCase.inventory.item;

import soat_fiap.siaes.application.gateways.inventory.item.ItemGateway;
import soat_fiap.siaes.domain.inventory.model.Item;

import java.util.UUID;

public class GetItemByIdUseCase {
    private final ItemGateway itemGateway;

    public GetItemByIdUseCase(ItemGateway itemGateway) {
        this.itemGateway = itemGateway;
    }

    public Item execute(UUID id) {
        return itemGateway.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não encontrado com ID: " + id));
    }
}
