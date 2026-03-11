package soat_fiap.siaes.application.useCase.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindByDocumentUseCaseTest {

    @Mock
    private UserGateway userGateway;

    private FindByDocumentUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new FindByDocumentUseCase(userGateway);
    }

    @Test
    void shouldFindUserByDocument() {
        String document = "39053344705";

        UserDomain expected = org.mockito.Mockito.mock(UserDomain.class);
        when(userGateway.findByDocument(document)).thenReturn(expected);

        UserDomain result = useCase.execute(document);

        assertSame(expected, result);
    }

}
