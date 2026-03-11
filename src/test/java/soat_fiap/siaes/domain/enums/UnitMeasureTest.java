package soat_fiap.siaes.domain.enums;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import static org.junit.jupiter.api.Assertions.*;

class UnitMeasureTest {

    @Test
    void shouldReturnCorrectDescriptionForUnit() {
        assertEquals("Unidade", UnitMeasure.UNIT.getDescription());
    }

    @Test
    void shouldReturnCorrectDescriptionForBox() {
        assertEquals("Caixa", UnitMeasure.BOX.getDescription());
    }

    @Test
    void shouldReturnCorrectDescriptionForLiter() {
        assertEquals("Litro", UnitMeasure.LT.getDescription());
    }

    @Test
    void allUnitMeasuresShouldHaveDescription() {
        for (UnitMeasure measure : UnitMeasure.values()) {
            assertNotNull(measure.getDescription());
            assertFalse(measure.getDescription().isBlank());
        }
    }
}
