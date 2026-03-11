package soat_fiap.siaes.infrastructure.persistence.user.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleEnumTest {

    @Test
    void shouldReturnTrueForValidRoles() {
        assertTrue(RoleEnum.contains("admin"));
        assertTrue(RoleEnum.contains("collaborator"));
        assertTrue(RoleEnum.contains("client"));
    }

    @Test
    void shouldIgnoreCaseWhenCheckingRole() {
        assertTrue(RoleEnum.contains("ADMIN"));
        assertTrue(RoleEnum.contains("Client"));
        assertTrue(RoleEnum.contains("cOlLaBoRaToR"));
    }

    @Test
    void shouldReturnFalseForInvalidRole() {
        assertFalse(RoleEnum.contains("manager"));
        assertFalse(RoleEnum.contains("user"));
        assertFalse(RoleEnum.contains("guest"));
    }

    @Test
    void shouldReturnFalseWhenRoleIsNull() {
        assertFalse(RoleEnum.contains(null));
    }

    @Test
    void shouldExposeCorrectRoleValue() {
        assertEquals("admin", RoleEnum.ADMIN.getRole());
        assertEquals("collaborator", RoleEnum.COLLABORATOR.getRole());
        assertEquals("client", RoleEnum.CLIENT.getRole());
    }
}
