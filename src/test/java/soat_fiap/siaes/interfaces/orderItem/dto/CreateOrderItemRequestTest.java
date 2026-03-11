package soat_fiap.siaes.interfaces.orderItem.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CreateOrderItemRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void should_create_valid_request() {
        CreateOrderItemRequest request = new CreateOrderItemRequest(UUID.randomUUID(), 5);

        Set<ConstraintViolation<CreateOrderItemRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void should_fail_when_part_id_is_null() {
        CreateOrderItemRequest request = new CreateOrderItemRequest(null, 5);

        Set<ConstraintViolation<CreateOrderItemRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .contains("O ID do item é obrigatório");
    }

    @Test
    void should_fail_when_quantity_is_invalid() {
        CreateOrderItemRequest request = new CreateOrderItemRequest(UUID.randomUUID(), 0);

        Set<ConstraintViolation<CreateOrderItemRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .contains("A quantidade deve ser no mínimo 1");
    }
}
