package soat_fiap.siaes.application.gateways.inventory.item;

import soat_fiap.siaes.domain.inventory.model.Item;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ItemGateway {
    Optional<Item> findById(UUID id);
    Item save(Item item);
    List<Item> findAll();
    boolean existsById(UUID id);
}
