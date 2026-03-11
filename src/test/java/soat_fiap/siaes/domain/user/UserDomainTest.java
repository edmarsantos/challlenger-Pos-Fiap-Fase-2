package soat_fiap.siaes.domain.user;

import org.junit.jupiter.api.Test;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserDomainTest {

    @Test
    void constructorWithoutId_shouldGenerateRandomId() {
        UserDomain user = new UserDomain(
                "Nome",
                "login",
                "123",
                "email@teste.com",
                "ADMIN",
                "12345678901"
        );

        assertNotNull(user.getId());
        assertEquals("Nome", user.getName());
        assertEquals("login", user.getLogin());
        assertEquals("123", user.getPassword());
        assertEquals("email@teste.com", user.getEmail());
        assertEquals("ADMIN", user.getRole());
        assertEquals("12345678901", user.getDocument());
    }

    @Test
    void restore_shouldKeepProvidedId() {
        UUID id = UUID.randomUUID();

        UserDomain user = UserDomain.restore(
                id,
                "Nome",
                "login",
                "123",
                "email@teste.com",
                "ADMIN",
                "12345678901"
        );

        assertEquals(id, user.getId());
    }

    @Test
    void updateProfile_shouldUpdateNameAndEmail() {
        UserDomain user = new UserDomain(
                "Nome",
                "login",
                "123",
                "old@teste.com",
                "ADMIN",
                "12345678901"
        );

        user.updateProfile("Novo Nome", "novo@teste.com");

        assertEquals("Novo Nome", user.getName());
        assertEquals("novo@teste.com", user.getEmail());
    }

    @Test
    void updateCredentials_shouldUpdateLoginAndPassword() {
        UserDomain user = new UserDomain(
                "Nome",
                "oldLogin",
                "oldPass",
                "email@teste.com",
                "ADMIN",
                "12345678901"
        );

        user.updateCredentials("newLogin", "newPass");

        assertEquals("newLogin", user.getLogin());
        assertEquals("newPass", user.getPassword());
    }

    @Test
    void updateRole_shouldUpdateRole() {
        UserDomain user = new UserDomain(
                "Edmar",
                "edmar",
                "123",
                "edmar@teste.com",
                "USER",
                "12345678901"
        );

        user.updateRole("ADMIN");

        assertEquals("ADMIN", user.getRole());
    }

    @Test
    void updateDocument_shouldUpdateDocument() {
        UserDomain user = new UserDomain(
                "Edmar",
                "edmar",
                "123",
                "edmar@teste.com",
                "USER",
                "12345678901"
        );

        user.updateDocument("99999999999");

        assertEquals("99999999999", user.getDocument());
    }

}
