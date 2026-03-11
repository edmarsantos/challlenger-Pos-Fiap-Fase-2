package soat_fiap.siaes.infrastructure.persistence.inventory.mappers;

import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;

public class PartMapper {

    public static PartEntity toEntity(Part part) {
        PartEntity entity = new PartEntity();


        entity.setId(part.getId());
        entity.setName(part.getName());
        entity.setUnitPrice(part.getUnitPrice());
        entity.setUnitMeasure(part.getUnitMeasure());

        entity.setQuantity(part.getQuantity());
        entity.setReservedQuantity(part.getReservedQuantity());
        entity.setMinimumStockQuantity(part.getMinimumStockQuantity());
        entity.setEan(part.getEan());
        entity.setManufacturer(part.getManufacturer());

        return entity;
    }

    public static Part toDomain(PartEntity entity) {
        Part part = new Part(
                entity.getName(),
                entity.getUnitPrice(),
                entity.getUnitMeasure(),
                entity.getQuantity(),
                entity.getReservedQuantity(),
                entity.getEan(),
                entity.getManufacturer(),
                entity.getMinimumStockQuantity()
        );

       ItemMapper.copyToDomain(entity, part);

        return part;
    }
}