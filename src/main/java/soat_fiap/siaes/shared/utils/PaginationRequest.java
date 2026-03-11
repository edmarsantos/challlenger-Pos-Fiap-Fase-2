package soat_fiap.siaes.shared.utils;

public record PaginationRequest(
        int page,
        int size,
        String sortBy,
        String direction
) {}
