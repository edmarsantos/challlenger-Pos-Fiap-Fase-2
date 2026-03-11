package soat_fiap.siaes.application.useCase.user;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.interfaces.user.dto.UpdateUserRequest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateUserUseCaseTest {

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private UpdateUserUseCase updateUserUseCase;

    @Test
    void shouldUpdateOnlyName() {
        UUID id = UUID.randomUUID();
        UserDomain existingUser = new UserDomain(id, "Antigo", "login", "pwd", "email@test.com", "USER", "72152533036");
        UpdateUserRequest updates = new UpdateUserRequest("Novo Nome", null, null);

        when(userGateway.findById(id)).thenReturn(existingUser);
        when(userGateway.updateUser(any(UserDomain.class))).thenAnswer(i -> i.getArguments()[0]);

        UserDomain result = updateUserUseCase.execute(id, updates);

        assertEquals("Novo Nome", result.getName());
        assertEquals("72152533036", result.getDocument());
        verify(userGateway).updateUser(any());
    }

}
