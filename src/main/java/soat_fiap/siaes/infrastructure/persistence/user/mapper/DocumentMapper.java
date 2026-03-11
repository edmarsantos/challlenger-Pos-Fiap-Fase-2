package soat_fiap.siaes.infrastructure.persistence.user.mapper;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import soat_fiap.siaes.domain.user.document.CNPJ;
import soat_fiap.siaes.domain.user.document.CPF;
import soat_fiap.siaes.domain.user.document.Document;

@Converter(autoApply = true)
public class DocumentMapper implements AttributeConverter<Document, String> {

    @Override
    public String convertToDatabaseColumn(Document document) {
        return document != null ? document.getValue() : null;
    }

    @Override
    public Document convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        if (dbData.length() == 11) return new CPF(dbData);
        else if (dbData.length() == 14) return new CNPJ(dbData);
        else throw new IllegalArgumentException("Documento inválido: " + dbData);
    }
}