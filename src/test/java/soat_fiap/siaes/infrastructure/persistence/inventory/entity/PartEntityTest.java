package soat_fiap.siaes.infrastructure.persistence.inventory.entity;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class PartEntityTest {

    @Test
    void reference__should_create_entity_with_id_only() {
        UUID id = UUID.randomUUID();

        PartEntity entity = PartEntity.reference(id);

        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(id);

        assertThat(entity.getQuantity()).isNull();
        assertThat(entity.getReservedQuantity()).isNull();
        assertThat(entity.getMinimumStockQuantity()).isNull();
        assertThat(entity.getEan()).isNull();
        assertThat(entity.getManufacturer()).isNull();
    }

    @Test
    void should_set_and_get_fields_correctly() {
        UUID id = UUID.randomUUID();

        PartEntity entity = new PartEntity();
        entity.setId(id);
        entity.setQuantity(10);
        entity.setReservedQuantity(2);
        entity.setMinimumStockQuantity(5);
        entity.setEan("7891234567890");
        entity.setManufacturer("Bosch");

        assertThat(entity.getId()).isEqualTo(id);
        assertThat(entity.getQuantity()).isEqualTo(10);
        assertThat(entity.getReservedQuantity()).isEqualTo(2);
        assertThat(entity.getMinimumStockQuantity()).isEqualTo(5);
        assertThat(entity.getEan()).isEqualTo("7891234567890");
        assertThat(entity.getManufacturer()).isEqualTo("Bosch");
    }

    @Test
    void builder__should_create_part_entity_correctly() {
        PartEntity entity = PartEntity.builder()
                .quantity(15)
                .reservedQuantity(3)
                .minimumStockQuantity(7)
                .ean("1234567890123")
                .manufacturer("Valeo")
                .build();

        assertThat(entity.getQuantity()).isEqualTo(15);
        assertThat(entity.getReservedQuantity()).isEqualTo(3);
        assertThat(entity.getMinimumStockQuantity()).isEqualTo(7);
        assertThat(entity.getEan()).isEqualTo("1234567890123");
        assertThat(entity.getManufacturer()).isEqualTo("Valeo");
    }

}
