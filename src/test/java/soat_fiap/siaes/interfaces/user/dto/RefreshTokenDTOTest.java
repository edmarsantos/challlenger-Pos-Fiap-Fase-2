package soat_fiap.siaes.interfaces.user.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class RefreshTokenDTOTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldCreateValidRefreshTokenDTO() {
        RefreshTokenDTO dto = new RefreshTokenDTO("valid-refresh-token-123");

        Set<ConstraintViolation<RefreshTokenDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldFailWhenRefreshTokenIsNull() {
        RefreshTokenDTO dto = new RefreshTokenDTO(null);

        Set<ConstraintViolation<RefreshTokenDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty());
        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .contains("O refresh token não pode estar vazio");
    }

    @Test
    void shouldFailWhenRefreshTokenIsEmpty() {
        RefreshTokenDTO dto = new RefreshTokenDTO("");

        Set<ConstraintViolation<RefreshTokenDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty());
        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .contains("O refresh token não pode estar vazio");
    }

    @Test
    void shouldFailWhenRefreshTokenIsBlank() {
        RefreshTokenDTO dto = new RefreshTokenDTO("   ");

        Set<ConstraintViolation<RefreshTokenDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty());
        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .contains("O refresh token não pode estar vazio");
    }

    @Test
    void shouldCreateValidRefreshTokenDTOWithLongToken() {
        String longToken = "a".repeat(500);
        RefreshTokenDTO dto = new RefreshTokenDTO(longToken);

        Set<ConstraintViolation<RefreshTokenDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldCreateValidRefreshTokenDTOWithSpecialCharacters() {
        RefreshTokenDTO dto = new RefreshTokenDTO("token-with-special_chars.123!@#");

        Set<ConstraintViolation<RefreshTokenDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
    }
}
