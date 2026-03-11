package soat_fiap.siaes.domain.user.document;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DocumentTest {

    @Test
    void shouldSanitizeInput() {
        Document doc = DocumentFactory.fromString("390.533.447-05");
        String value = doc.getValue();

        assertTrue(value.matches("\\d+"), "Deveria conter apenas números");
        assertEquals(11, value.length());  }

    @Test
    void shouldIdentifyCorrectTypeCPF() {
        Document doc = DocumentFactory.fromString("39053344705");
        assertInstanceOf(CPF.class, doc);
    }

    @Test
    void shouldIdentifyCorrectTypeCNPJ() {
        Document doc = DocumentFactory.fromString("11444777000161");
        assertInstanceOf(CNPJ.class, doc);
    }

    @Test
    void shouldThrowErrorWhenValueIsMissing() {
        assertThrows(IllegalArgumentException.class, () -> new CPF(null));
        assertThrows(IllegalArgumentException.class, () -> new CPF(""));
    }
}
