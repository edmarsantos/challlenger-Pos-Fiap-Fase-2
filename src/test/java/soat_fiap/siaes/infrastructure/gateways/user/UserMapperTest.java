package soat_fiap.siaes.infrastructure.gateways.user;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.gateways.user.UserMapper;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class UserMapperTest {

    @Test
    void shouldConvertDomainToEntityWithEncodedPassword() {
        PasswordEncoder encoder = mock(PasswordEncoder.class);

        when(encoder.encode("123456")).thenReturn("encoded-password");

        UserDomain domain = mock(UserDomain.class);
        when(domain.getName()).thenReturn("Nome");
        when(domain.getLogin()).thenReturn("login");
        when(domain.getPassword()).thenReturn("123456");
        when(domain.getDocument()).thenReturn("98765432100");
        when(domain.getEmail()).thenReturn("test@email.com");

        UserEntity entity = UserMapper.toEntity(domain, encoder);

        assertNotNull(entity);
        assertEquals("Nome", entity.getName());
        assertEquals("login", entity.getLogin());
        assertEquals("encoded-password", entity.getPassword());
        assertEquals(RoleEnum.CLIENT, entity.getRole());
        assertEquals("987.654.321-00", entity.getDocumentAsString());
        assertEquals("test@email.com", entity.getEmail());

        verify(encoder).encode("123456");
    }

    @Test
    void shouldConvertDomainToEntityForUpdate() {
        UUID id = UUID.randomUUID();

        UserDomain domain = mock(UserDomain.class);
        when(domain.getId()).thenReturn(id);
        when(domain.getName()).thenReturn("Nome2");
        when(domain.getLogin()).thenReturn("login2");
        when(domain.getPassword()).thenReturn("senha-ja-criptografada");
        when(domain.getEmail()).thenReturn("test2@email.com");
        when(domain.getDocument()).thenReturn("98765432100");

        UserEntity entity = UserMapper.toEntityUpdate(domain);

        assertNotNull(entity);
        assertEquals(id, entity.getId());
        assertEquals("Nome2", entity.getName());
        assertEquals("login2", entity.getLogin());
        assertEquals("senha-ja-criptografada", entity.getPassword());
        assertEquals(RoleEnum.CLIENT, entity.getRole());
        assertEquals("987.654.321-00", entity.getDocumentAsString());
        assertEquals("test2@email.com", entity.getEmail());
    }

    @Test
    @DisplayName("Deve converter UserEntity para UserDomain")
    void shouldConvertEntityToDomain() {
        UUID id = UUID.randomUUID();

        UserEntity entity = mock(UserEntity.class);
        when(entity.getId()).thenReturn(id);
        when(entity.getName()).thenReturn("Nome3");
        when(entity.getLogin()).thenReturn("login3");
        when(entity.getPassword()).thenReturn("senha-criptografada");
        when(entity.getEmail()).thenReturn("test3@email.com");
        when(entity.getDocumentAsString()).thenReturn("11122233344");
        when(entity.getRole()).thenReturn(RoleEnum.CLIENT);

        UserDomain domain = UserMapper.toDomainObj(entity);

        assertNotNull(domain);
        assertEquals(id, domain.getId());
        assertEquals("Nome3", domain.getName());
        assertEquals("login3", domain.getLogin());
        assertEquals("senha-criptografada", domain.getPassword());
        assertEquals("test3@email.com", domain.getEmail());
        assertEquals(RoleEnum.CLIENT.getRole(), domain.getRole());
        assertEquals("11122233344", domain.getDocument());
    }
}
