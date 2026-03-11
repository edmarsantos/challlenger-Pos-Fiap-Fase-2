package soat_fiap.siaes.infrastructure.persistence.inventory.mappers;

import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.ItemEntity;

import java.util.UUID;

public final class ItemMapper {

    private ItemMapper() {}

    public static void copyToEntity(Item domain, ItemEntity entity) {
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setUnitPrice(domain.getUnitPrice());
        entity.setUnitMeasure(domain.getUnitMeasure());
    }

    public static void copyToDomain(ItemEntity entity, Item domain) {
        setId(domain, entity.getId());
    }

    private static void setId(Item domain, UUID id) {
        try {
            var method = Item.class.getDeclaredMethod("setId", UUID.class);
            method.setAccessible(true);
            method.invoke(domain, id);
        } catch (Exception e) {
            throw new IllegalStateException("Não foi possível encontrar o ID no domínio via mapper", e);
        }
    }

}
