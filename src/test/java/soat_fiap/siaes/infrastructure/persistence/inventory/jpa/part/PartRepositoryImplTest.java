package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.part;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@Import(PartRepositoryImpl.class)
class PartRepositoryImplTest {

    @Autowired
    private PartRepositoryImpl repository;

    private Part buildPart(String ean, int quantity, int min) {
        return new Part(
                "Filtro de Óleo",
                BigDecimal.valueOf(30),
                UnitMeasure.UNIT,
                quantity,
                0,
                ean,
                "Bosch",
                min
        );
    }

    @Test
    void save_shouldPersistAndReturnPart() {
        Part part = buildPart("111", 10, 5);

        Part saved = repository.save(part);

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEan()).isEqualTo("111");
    }

    @Test
    void findById_shouldReturnPartWhenExists() {
        Part saved = repository.save(buildPart("222", 10, 5));

        var result = repository.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getEan()).isEqualTo("222");
    }

    @Test
    void findAll_shouldReturnPagedResultWithSorting() {
        repository.save(buildPart("333", 10, 5));

        PaginationRequest request =
                new PaginationRequest(0, 10, "name", "DESC");

        PageResponse<Part> response = repository.findAll(request);

        assertThat(response.content()).hasSize(1);
        assertThat(response.totalElements()).isEqualTo(1);
        assertThat(response.number()).isZero();
        assertThat(response.size()).isEqualTo(10);
    }

    @Test
    void findPartsBelowMinimumStock_shouldReturnOnlyLowStockParts() {
        repository.save(buildPart("444", 2, 5));   // abaixo do mínimo
        repository.save(buildPart("555", 10, 5));  // estoque OK

        List<Part> result = repository.findPartsBelowMinimumStock();

        assertThat(result)
                .hasSize(1)
                .extracting(Part::getEan)
                .containsExactly("444");
    }
}
