package soat_fiap.siaes.domain.user.document;

public class DocumentFactory {
    public static Document fromString(String value) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Valor não deve ser vazio");
        }

        String numeric = value.replaceAll("\\D", "");

        if (numeric.length() == 11) return new CPF(numeric);
        if (numeric.length() == 14) return new CNPJ(numeric);
        throw new IllegalArgumentException("Documento inválido: " + value);
    }
}