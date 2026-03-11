package soat_fiap.siaes.domain.user.enuns;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.user.enums.DocumentType;

import static org.junit.jupiter.api.Assertions.*;

class DocumentTypeTest {

    @Test
    void shouldContainCpfAndCnpjValues() {
        DocumentType[] values = DocumentType.values();

        assertEquals(2, values.length);
        assertEquals(DocumentType.CPF, values[0]);
        assertEquals(DocumentType.CNPJ, values[1]);
    }

    @Test
    void shouldParseEnumByName() {
        assertEquals(DocumentType.CPF, DocumentType.valueOf("CPF"));
        assertEquals(DocumentType.CNPJ, DocumentType.valueOf("CNPJ"));
    }

    @Test
    void shouldThrowExceptionForInvalidEnumName() {
        assertThrows(IllegalArgumentException.class, () -> DocumentType.valueOf("RG"));
        assertThrows(IllegalArgumentException.class, () -> DocumentType.valueOf(""));
        assertThrows(NullPointerException.class, () -> DocumentType.valueOf(null));
    }

}
