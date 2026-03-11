package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.part;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class PartJpaRepositoryTest {

    @Autowired
    private PartJpaRepository partJpaRepository;

    @Autowired
    private TestEntityManager entityManager;

    private PartEntity createPart(String ean, int qty, int minQty) {
        PartEntity part = new PartEntity();
        part.setName("Peça " + ean);
        part.setUnitPrice(BigDecimal.TEN);
        part.setUnitMeasure(UnitMeasure.UNIT);
        part.setEan(ean);
        part.setQuantity(qty);
        part.setMinimumStockQuantity(minQty);
        return part;
    }

    @Test
    void findPartsBelowMinimumStock__should_return_low_stock_parts() {

        PartEntity p1 = createPart("EAN1", 5, 10);
        PartEntity p2 = createPart("EAN2", 15, 10);
        PartEntity p3 = createPart("EAN3", 2, 5);

        entityManager.persist(p1);
        entityManager.persist(p2);
        entityManager.persist(p3);
        entityManager.flush();

        List<PartEntity> result = partJpaRepository.findPartsBelowMinimumStock();

        assertThat(result)
                .hasSize(2)
                .extracting(PartEntity::getEan)
                .containsExactlyInAnyOrder("EAN1", "EAN3");
    }

    @Test
    void existsByEanAndIdNot__should_return_true_when_other_part_has_same_ean() {

        PartEntity p1 = createPart("EAN_DUPLICADO", 10, 2);
        PartEntity p2 = createPart("EAN_UNICO", 10, 2);

        entityManager.persist(p1);
        entityManager.persist(p2);
        entityManager.flush();

        UUID p1Id = p1.getId();
        UUID p2Id = p2.getId();

        assertThat(partJpaRepository.existsByEanAndIdNot("EAN_DUPLICADO", p2Id)).isTrue();

        assertThat(partJpaRepository.existsByEanAndIdNot("EAN_DUPLICADO", p1Id)).isFalse();
    }

    @Test
    void findByEan__should_return_part() {

        PartEntity p1 = createPart("CORREIA", 10, 2);
        entityManager.persist(p1);
        entityManager.flush();

        Optional<PartEntity> result = partJpaRepository.findByEan("CORREIA");

        assertThat(result).isPresent();
        assertThat(result.get().getEan()).isEqualTo("CORREIA");
    }

}
