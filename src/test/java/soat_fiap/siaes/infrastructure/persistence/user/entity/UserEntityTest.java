package soat_fiap.siaes.infrastructure.persistence.user.entity;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserEntityTest {

    @Test
    void shouldCreateUserEntityWithAllFields() {
        UUID id = UUID.randomUUID();

        UserEntity user = new UserEntity(
                id,
                "Nome",
                "login123",
                "senha123",
                "teste@email.com",
                RoleEnum.CLIENT,
                "390.533.447-05"
        );

        assertEquals(id, user.getId());
        assertEquals("Nome", user.getName());
        assertEquals("login123", user.getLogin());
        assertEquals("senha123", user.getPassword());
        assertEquals("teste@email.com", user.getEmail());
        assertEquals(RoleEnum.CLIENT, user.getRole());
        assertNotNull(user.getDocument());
    }

    @Test
    void shouldFormatDocumentCorrectly() {
        UserEntity user = new UserEntity(
                "Nome",
                "login01",
                "123456",
                RoleEnum.ADMIN,
                "39053344705",
                "teste2@email.com"
        );

        assertEquals("390.533.447-05", user.getDocumentAsString());
    }

    @Test
    void shouldReturnCorrectAuthorities() {
        UserEntity user = new UserEntity(
                "Nome",
                "login",
                "123",
                RoleEnum.ADMIN,
                "39053344705",
                "teste@email.com"
        );

        Collection<? extends GrantedAuthority> authorities = user.getAuthorities();

        assertEquals(1, authorities.size());
        assertTrue(
                authorities.stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))
        );
    }

    @Test
    void shouldReturnUsernameAndPasswordCorrectly() {
        UserEntity user = new UserEntity(
                "Nome3",
                "login3",
                "senhaSegura",
                RoleEnum.CLIENT,
                "39053344705",
                "teste3@email.com"
        );

        assertEquals("login3", user.getUsername());
        assertEquals("senhaSegura", user.getPassword());
    }

    @Test
    void shouldReturnTrueForAllUserDetailsFlags() {
        UserEntity user = new UserEntity(
                "Nome4",
                "login4",
                "123",
                RoleEnum.CLIENT,
                "39053344705",
                "login4@email.com"
        );

        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
        assertTrue(user.isEnabled());
    }

    @Test
    void shouldValidateRoleCorrectly() {
        UserEntity user = new UserEntity(
                "Nome5",
                "login5",
                "123",
                RoleEnum.CLIENT,
                "39053344705",
                "teste5@email.com"
        );

        assertTrue(user.hasRole(RoleEnum.CLIENT));
        assertFalse(user.hasRole(RoleEnum.ADMIN));
    }

    @Test
    void shouldReturnIdAsString() {
        UUID id = UUID.randomUUID();
        UserEntity user = new UserEntity(id);

        assertEquals(id.toString(), user.getIdAsString());
    }

    @Test
    void shouldAllowUpdatingNameAndRole() {
        UserEntity user = new UserEntity(
                "Original",
                "login",
                "123",
                RoleEnum.CLIENT,
                "39053344705",
                "teste@email.com"
        );

        user.setName("Novo Nome");
        user.setRole(RoleEnum.ADMIN);

        assertEquals("Novo Nome", user.getName());
        assertEquals(RoleEnum.ADMIN, user.getRole());
    }

}
