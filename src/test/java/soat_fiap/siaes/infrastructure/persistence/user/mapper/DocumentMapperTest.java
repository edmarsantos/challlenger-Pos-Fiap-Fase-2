package soat_fiap.siaes.infrastructure.persistence.user.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.user.document.CNPJ;
import soat_fiap.siaes.domain.user.document.CPF;
import soat_fiap.siaes.domain.user.document.Document;

import static org.junit.jupiter.api.Assertions.*;

public class DocumentMapperTest {

    private DocumentMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new DocumentMapper();
    }


    @Test
    void shouldConvertCPFToDatabaseColumn() {
        Document cpf = new CPF("39053344705");

        String value = mapper.convertToDatabaseColumn(cpf);

        assertEquals("39053344705", value);
    }

    @Test
    void shouldConvertCNPJToDatabaseColumn() {
        Document cnpj = new CNPJ("11222333000181");

        String value = mapper.convertToDatabaseColumn(cnpj);

        assertEquals("11222333000181", value);
    }

    @Test
    void shouldReturnNullWhenConvertingNullToDatabaseColumn() {
        String value = mapper.convertToDatabaseColumn(null);

        assertNull(value);
    }

    @Test
    void shouldConvertDatabaseValueToCPF() {
        Document document = mapper.convertToEntityAttribute("39053344705");

        assertInstanceOf(CPF.class, document);
        assertEquals("39053344705", document.getValue());
    }

    @Test
    void shouldConvertDatabaseValueToCNPJ() {
        Document document = mapper.convertToEntityAttribute("11222333000181");

        assertInstanceOf(CNPJ.class, document);
        assertEquals("11222333000181", document.getValue());
    }

    @Test
    void shouldReturnNullWhenDatabaseValueIsNull() {
        Document document = mapper.convertToEntityAttribute(null);

        assertNull(document);
    }

    @Test
    void shouldThrowExceptionForInvalidDocumentLength() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> mapper.convertToEntityAttribute("123")
        );

        assertEquals("Documento inválido: 123", exception.getMessage());
    }

}
