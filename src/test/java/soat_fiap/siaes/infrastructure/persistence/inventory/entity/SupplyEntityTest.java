package soat_fiap.siaes.infrastructure.persistence.inventory.entity;

import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SupplyEntityTest {

    @Test
    void should_create_empty_entity_with_no_args_constructor() {
        SupplyEntity entity = new SupplyEntity();

        assertThat(entity).isNotNull();
        assertThat(entity.getAvailable()).isNull();
        assertThat(entity.getSupplier()).isNull();
    }

    @Test
    void should_set_and_get_fields_correctly() {
        SupplyEntity entity = new SupplyEntity();

        entity.setAvailable(true);
        entity.setSupplier("Fornecedor nakata");

        assertThat(entity.getAvailable()).isTrue();
        assertThat(entity.getSupplier()).isEqualTo("Fornecedor nakata");
    }

    @Test
    void builder__should_create_supply_entity_correctly() {
        SupplyEntity entity = SupplyEntity.builder()
                .available(false)
                .supplier("Shell")
                .build();

        assertThat(entity.getAvailable()).isFalse();
        assertThat(entity.getSupplier()).isEqualTo("Shell");
    }
}
