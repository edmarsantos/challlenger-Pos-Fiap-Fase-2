package soat_fiap.siaes.application.useCase.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.shared.utils.PageResponse;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindAllUserUseCaseTest {

    @Mock
    private UserGateway userGateway;

    private FindAllUserUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new FindAllUserUseCase(userGateway);
    }

    @Test
    void shouldReturnPagedUsers() {
        int page = 0;
        int size = 10;

        @SuppressWarnings("unchecked")
        PageResponse<UserDomain> expected = (PageResponse<UserDomain>) mock(PageResponse.class);

        when(userGateway.findAll(page, size)).thenReturn(expected);

        PageResponse<UserDomain> result = useCase.execute(page, size);

        assertSame(expected, result);
    }

}
