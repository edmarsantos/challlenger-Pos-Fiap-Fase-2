package soat_fiap.siaes.infrastructure.gateways.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.domain.user.document.Document;
import soat_fiap.siaes.infrastructure.gateways.user.UserRepositoryGateway;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserRepositoryGatewayTest {

    @Mock
    private UserJpaRepository repository;

    @Mock
    private PasswordEncoder encoder;

    @InjectMocks
    private UserRepositoryGateway gateway;

    @Test
    void shouldCreateUser() {
        UserDomain domain = new UserDomain(
                null,
                "João",
                "joao",
                "123456",
                "joao@email.com",
                "CLIENT",
                "98765432100" // CPF válido
        );

        when(encoder.encode("123456")).thenReturn("encoded");

        UserEntity savedEntity = new UserEntity(
                UUID.randomUUID(),
                "Nome",
                "login",
                "encoded",
                "test@email.com",
                RoleEnum.CLIENT,
                "987.654.321-00"
        );

        when(repository.save(any(UserEntity.class))).thenReturn(savedEntity);

        UserDomain result = gateway.createUser(domain);

        assertNotNull(result);
    }

    @Test
    void shouldUpdateUser() {
        UUID id = UUID.randomUUID();

        UserDomain domain = new UserDomain(
                id,
                "Nome",
                "login",
                "senha-criptografada",
                "test@email.com",
                "CLIENT",
                "98765432100"
        );

        UserEntity savedEntity = new UserEntity(
                id,
                "Nome",
                "login",
                "senha-criptografada",
                "test@email.com",
                RoleEnum.CLIENT,
                "987.654.321-00"
        );

        when(repository.save(any(UserEntity.class))).thenReturn(savedEntity);

        UserDomain result = gateway.updateUser(domain);

        assertNotNull(result);
    }

    @Test
    void shouldDeleteUserById() {
        UUID id = UUID.randomUUID();

        assertDoesNotThrow(() -> gateway.deleteById(id));
        verify(repository).deleteById(id);
    }

    @Test
    void shouldFindUserById() {
        UUID id = UUID.randomUUID();

        UserEntity entity = new UserEntity(
                id,
                "Nome",
                "login",
                "senha",
                "test@email.com",
                RoleEnum.CLIENT,
                "987.654.321-00"
        );

        when(repository.findById(id)).thenReturn(Optional.of(entity));

        UserDomain result = gateway.findById(id);

        assertNotNull(result);
        assertEquals(id, result.getId());
    }

    @Test
    void shouldThrowExceptionWhenUserNotFoundById() {
        UUID id = UUID.randomUUID();

        when(repository.findById(id)).thenReturn(Optional.empty());

        RuntimeException exception =
                assertThrows(RuntimeException.class,
                        () -> gateway.findById(id));

        assertEquals("Usuário não encontrado", exception.getMessage());
    }

    @Test
    void shouldFindAllUsersPaged() {
        UserEntity entity = new UserEntity(
                UUID.randomUUID(),
                "Nome",
                "login",
                "senha",
                "test@email.com",
                RoleEnum.CLIENT,
                "987.654.321-00"
        );

        Page<UserEntity> page =
                new PageImpl<>(List.of(entity), PageRequest.of(0, 10), 1);

        when(repository.findAll(any(PageRequest.class))).thenReturn(page);

        PageResponse<UserDomain> response = gateway.findAll(0, 10);

        assertEquals(1, response.content().size());
    }

    @Test
    void shouldFindUserByDocument() {
        UserEntity entity = new UserEntity(
                UUID.randomUUID(),
                "Nome",
                "login",
                "senha",
                "test@email.com",
                RoleEnum.CLIENT,
                "987.654.321-00"
        );

        when(repository.findByDocument(any()))
                .thenReturn(Optional.of(entity));

        UserDomain result = gateway.findByDocument("98765432100");

        assertNotNull(result);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFoundByDocument() {
        when(repository.findByDocument(any(Document.class)))
                .thenReturn(Optional.empty());

        RuntimeException exception =
                assertThrows(RuntimeException.class,
                        () -> gateway.findByDocument("98765432100"));

        assertTrue(exception.getMessage().contains("Usuário não encontrado documento"));
    }

    @Test
    void shouldCheckExistsByDocumentAndIdNot() {
        UUID id = UUID.randomUUID();

        when(repository.existsByDocumentAndIdNot(any(Document.class), eq(id)))
                .thenReturn(true);

        assertTrue(gateway.existsByDocumentAndIdNot("98765432100", id));
    }

    @Test
    void shouldCheckExistsByLoginOrDocument() {
        when(repository.existsByLoginOrDocument(eq("login"), any(Document.class)))
                .thenReturn(true);

        assertTrue(gateway.existsByLoginOrDocument("login", "98765432100"));
    }
}
