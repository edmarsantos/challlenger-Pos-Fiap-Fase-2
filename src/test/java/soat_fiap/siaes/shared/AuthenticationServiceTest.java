package soat_fiap.siaes.shared;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.interfaces.user.dto.LoginRequest;
import soat_fiap.siaes.interfaces.user.dto.LoginResponse;
import soat_fiap.siaes.interfaces.user.dto.MessageDTO;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceTest {

    @Mock
    private UserJpaRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private AuthenticationService authenticationService;

    @BeforeEach
    void setUp() {
        authenticationService = new AuthenticationService(userRepository, passwordEncoder, "secret");
    }

    @Test
    void shouldLoadUserByUsernameSuccessfully() {
        UserEntity user = new UserEntity(UUID.randomUUID(), "Name", "login", "encodedPass", "email", RoleEnum.CLIENT,
                "390.533.447-05");
        when(userRepository.findByLogin("login")).thenReturn(Optional.of(user));

        UserDetails userDetails = authenticationService.loadUserByUsername("login");

        assertNotNull(userDetails);
        assertEquals("login", userDetails.getUsername());
        assertEquals("encodedPass", userDetails.getPassword());
    }

    @Test
    void shouldThrowExceptionWhenUserNotFoundByUsername() {
        when(userRepository.findByLogin("login")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> authenticationService.loadUserByUsername("login"));
    }

    @Test
    void shouldAuthenticateSuccessfully() {
        LoginRequest loginRequest = new LoginRequest("login", "password");
        UserEntity user = new UserEntity(UUID.randomUUID(), "Name", "login", "encodedPass", "email", RoleEnum.CLIENT,
                "390.533.447-05");

        when(userRepository.findByLogin("login")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password", "encodedPass")).thenReturn(true);

        ResponseEntity<?> response = authenticationService.authenticate(loginRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof LoginResponse);
        LoginResponse loginResponse = (LoginResponse) response.getBody();
        assertNotNull(loginResponse.accessToken());
        assertNotNull(loginResponse.refreshToken());
    }

    @Test
    void shouldFailAuthenticationWhenUserNotFound() {
        LoginRequest loginRequest = new LoginRequest("login", "password");
        when(userRepository.findByLogin("login")).thenReturn(Optional.empty());

        ResponseEntity<?> response = authenticationService.authenticate(loginRequest);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertTrue(response.getBody() instanceof MessageDTO);
        assertEquals("Usuário ou senha inválidos", ((MessageDTO) response.getBody()).message());
    }

    @Test
    void shouldFailAuthenticationWhenPasswordIsInvalid() {
        LoginRequest loginRequest = new LoginRequest("login", "password");
        UserEntity user = new UserEntity(UUID.randomUUID(), "Name", "login", "encodedPass", "email", RoleEnum.CLIENT,
                "390.533.447-05");

        when(userRepository.findByLogin("login")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password", "encodedPass")).thenReturn(false);

        ResponseEntity<?> response = authenticationService.authenticate(loginRequest);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Usuário ou senha inválidos", ((MessageDTO) response.getBody()).message());
    }

    @Test
    void shouldGenerateToken() {
        UserEntity user = new UserEntity(UUID.randomUUID(), "Name", "login", "encodedPass", "email", RoleEnum.CLIENT,
                "390.533.447-05");

        String token = authenticationService.generateToken(user);

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void shouldGenerateRefreshToken() {
        UserEntity user = new UserEntity(UUID.randomUUID(), "Name", "login", "encodedPass", "email", RoleEnum.CLIENT,
                "390.533.447-05");

        String token = authenticationService.generateRefreshToken(user);

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void shouldValidateToken() {
        UserEntity user = new UserEntity(UUID.randomUUID(), "Name", "login", "encodedPass", "email", RoleEnum.CLIENT,
                "390.533.447-05");
        String token = authenticationService.generateToken(user);

        String subject = authenticationService.validateToken(token);

        assertEquals("login", subject);
    }
}
