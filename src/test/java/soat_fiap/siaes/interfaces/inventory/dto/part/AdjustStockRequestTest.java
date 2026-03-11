package soat_fiap.siaes.interfaces.inventory.dto.part;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AdjustStockRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldCreateValidRequestWithPositiveAdjustment() {
        AdjustStockRequest request = new AdjustStockRequest(10);

        Set<ConstraintViolation<AdjustStockRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRequestWithNegativeAdjustment() {
        AdjustStockRequest request = new AdjustStockRequest(-5);

        Set<ConstraintViolation<AdjustStockRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRequestWithZeroAdjustment() {
        AdjustStockRequest request = new AdjustStockRequest(0);

        Set<ConstraintViolation<AdjustStockRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldFailWhenAdjustmentIsNull() {
        AdjustStockRequest request = new AdjustStockRequest(null);

        Set<ConstraintViolation<AdjustStockRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertEquals(1, violations.size());
    }

    @Test
    void shouldCreateValidRequestWithLargePositiveValue() {
        AdjustStockRequest request = new AdjustStockRequest(Integer.MAX_VALUE);

        Set<ConstraintViolation<AdjustStockRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRequestWithLargeNegativeValue() {
        AdjustStockRequest request = new AdjustStockRequest(Integer.MIN_VALUE);

        Set<ConstraintViolation<AdjustStockRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }
}
