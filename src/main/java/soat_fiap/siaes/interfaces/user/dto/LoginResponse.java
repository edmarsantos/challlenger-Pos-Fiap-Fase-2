package soat_fiap.siaes.interfaces.user.dto;

import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;

public record LoginResponse(
        String accessToken,
        String refreshToken,
        String username,
        RoleEnum roleEnum
) {
}
