package soat_fiap.siaes.infrastructure.persistence.inventory.mappers;


import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;

public class SupplyMapper {

    private SupplyMapper() {}

    public static SupplyEntity toEntity(Supply supply) {
        SupplyEntity entity = new SupplyEntity();


        entity.setId(supply.getId());
        entity.setName(supply.getName());
        entity.setUnitPrice(supply.getUnitPrice());
        entity.setUnitMeasure(supply.getUnitMeasure());

        entity.setSupplier(supply.getSupplier());
        entity.setAvailable(supply.getAvailable());

        return entity;
    }

    public static Supply toDomain(SupplyEntity entity) {
        Supply supply = new Supply(
                entity.getName(),
                entity.getUnitPrice(),
                entity.getUnitMeasure(),
                entity.getSupplier(),
                entity.getAvailable()
        );

        ItemMapper.copyToDomain(entity, supply);

        return supply;
    }
}
