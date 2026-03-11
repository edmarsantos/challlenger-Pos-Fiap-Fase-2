package soat_fiap.siaes.application.useCase.user;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CreateUserUseCaseTest {

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private CreateUserUseCase createUserUseCase;

    @Test
    void shouldCreateUserSuccessfully() {
        UserDomain user = new UserDomain("Nome", "login", "pwd", "email@test.com", "ADMIN", "72152533036");

        when(userGateway.existsByLoginOrDocument(anyString(), anyString())).thenReturn(false);
        when(userGateway.createUser(user)).thenReturn(user);

        UserDomain result = createUserUseCase.execute(user);

        assertNotNull(result);
        verify(userGateway, times(1)).createUser(user);
    }

    @Test
    void shouldThrowExceptionWhenUserExists() {
        UserDomain user = new UserDomain("Nome", "login", "pwd", "email@test.com", "ADMIN", "72152533036");

        when(userGateway.existsByLoginOrDocument(user.getLogin(), user.getDocument())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> createUserUseCase.execute(user));

        assertEquals("Login ou Documento já está em uso por outro usuário", exception.getMessage());
        verify(userGateway, never()).createUser(any());
    }

}
