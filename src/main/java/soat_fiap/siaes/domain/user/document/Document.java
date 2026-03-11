package soat_fiap.siaes.domain.user.document;

import soat_fiap.siaes.domain.user.enums.DocumentType;

public abstract class Document {
    protected final String value;

    protected Document(String value) {
        if (value == null) throw new IllegalArgumentException("Valor não deve ser nulo");
        if (value.trim().isEmpty()) throw new IllegalArgumentException("Valor não deve ser vazio");
        this.value = sanitizeDocument(value);

        if (!this.isValid()) throw new IllegalArgumentException("Documento inválido");
    }

    protected String sanitizeDocument(String document) {
        return document.replaceAll("[^0-9]", "").trim();
    }

    public String getValue() {
        return value;
    }

    public abstract DocumentType getType();
    public abstract boolean isValid();
    public abstract String getDocumentFormatted();
}