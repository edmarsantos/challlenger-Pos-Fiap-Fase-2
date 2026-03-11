package soat_fiap.siaes.application.useCase.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;

import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteUserUseCaseTest {

    @Mock
    private UserGateway userGateway;

    private DeleteUserUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new DeleteUserUseCase(userGateway);
    }

    @Test
    void shouldFindAndDeleteUserById() {
        UUID id = UUID.randomUUID();

        UserDomain existing = UserDomain.restore(
                id, "Nome", "login", "senha", "email@teste.com", "ADMIN", "39053344705"
        );

        when(userGateway.findById(id)).thenReturn(existing);

        useCase.execute(id);

        InOrder inOrder = inOrder(userGateway);
        inOrder.verify(userGateway).findById(id);

        inOrder.verify(userGateway).deleteById(existing.getId());
    }
}
