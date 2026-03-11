package soat_fiap.siaes.infrastructure.persistence.user.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RoleEnum {
    ADMIN("admin"),
    COLLABORATOR("collaborator"),
    CLIENT("client");

    private final String role;

    public static boolean contains(String role) {
        if (role == null) return false;
        for (RoleEnum r : RoleEnum.values()) {
            if (r.getRole().equalsIgnoreCase(role)) {
                return true;
            }
        }
        return false;
    }
}
