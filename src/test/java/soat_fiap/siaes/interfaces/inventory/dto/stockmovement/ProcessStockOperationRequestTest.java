package soat_fiap.siaes.interfaces.inventory.dto.stockmovement;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProcessStockOperationRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldCreateValidRequestWithReserveStockOperation() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.RESERVE_STOCK, 10);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRequestWithConfirmReservationOperation() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.CONFIRM_RESERVATION, 5);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRequestWithCancelReservationOperation() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.CANCEL_RESERVATION, 3);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldFailWhenOperationIsNull() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(null, 10);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertEquals(1, violations.size());
    }

    @Test
    void shouldFailWhenQuantityIsNull() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.RESERVE_STOCK, null);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.size() >= 1);
    }

    @Test
    void shouldFailWhenQuantityIsZero() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.RESERVE_STOCK, 0);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test
    void shouldFailWhenQuantityIsNegative() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.RESERVE_STOCK, -5);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRequestWithLargeQuantity() {
        ProcessStockOperationRequest request = new ProcessStockOperationRequest(
                StockOperation.RESERVE_STOCK, 1000000);

        Set<ConstraintViolation<ProcessStockOperationRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }
}
