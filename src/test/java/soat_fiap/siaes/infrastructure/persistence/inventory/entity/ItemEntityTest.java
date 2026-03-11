package soat_fiap.siaes.infrastructure.persistence.inventory.entity;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.ItemEntity;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ItemEntityTest {

    @Test
    void should_set_and_get_common_fields() {
        TestItemEntity item = new TestItemEntity();

        UUID id = UUID.randomUUID();
        item.setId(id);
        item.setName("Pneu pirelli");
        item.setUnitPrice(new BigDecimal("135.90"));
        item.setUnitMeasure(UnitMeasure.LT);

        assertThat(item.getId()).isEqualTo(id);
        assertThat(item.getName()).isEqualTo("Pneu pirelli");
        assertThat(item.getUnitPrice()).isEqualByComparingTo("135.90");
        assertThat(item.getUnitMeasure()).isEqualTo(UnitMeasure.LT);
    }

    static class TestItemEntity extends ItemEntity {
    }
}
