package soat_fiap.siaes.domain.user.document;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import soat_fiap.siaes.domain.user.document.*;

import static org.junit.jupiter.api.Assertions.*;

class DocumentFactoryTest {

    @Test
    void shouldCreateCPF() {
        Document doc = DocumentFactory.fromString("390.533.447-05");

        assertNotNull(doc);
        assertInstanceOf(CPF.class, doc);
    }

    @Test
    void shouldCreateCNPJ() {
        Document doc = DocumentFactory.fromString("11.444.777/0001-61");

        assertNotNull(doc);
        assertInstanceOf(CNPJ.class, doc);
    }
    @ParameterizedTest
    @ValueSource(strings = {"123", "123456789012", "", "   "})
    void shouldThrowExceptionForInvalidFormat(String invalidDoc) {
        assertThrows(IllegalArgumentException.class, () -> DocumentFactory.fromString(invalidDoc));
    }
}
