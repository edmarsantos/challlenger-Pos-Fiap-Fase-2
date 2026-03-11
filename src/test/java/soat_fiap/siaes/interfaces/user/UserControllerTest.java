package soat_fiap.siaes.interfaces.user;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.user.*;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.interfaces.user.dto.CreateUserRequest;
import soat_fiap.siaes.interfaces.user.dto.UpdateUserRequest;
import soat_fiap.siaes.interfaces.user.dto.UserDTOMapper;


import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreateUserUseCase createUserUseCase;

    @MockitoBean
    private UpdateUserUseCase updateUserUseCase;

    @MockitoBean
    private FindAllUserUseCase findAllUserUseCase;

    @MockitoBean
    private DeleteUserUseCase deleteUserUseCase;

    @MockitoBean
    private FindByDocumentUseCase findByDocumentUseCase;

    @MockitoBean
    private UserDTOMapper userDTOMapper;

    @Test
    void shouldCreateUser() throws Exception {
        CreateUserRequest request = new CreateUserRequest(
                "Nome",
                "login123",
                "123456",
                "39053344705",
                "teste@email.com"
        );

        UserDomain domain = new UserDomain(
                UUID.randomUUID(),
                "Nome",
                "login123",
                "123456",
                "teste@email.com",
                "CLIENT",
                "39053344705"
        );

        Mockito.when(userDTOMapper.toUser(request)).thenReturn(domain);
        Mockito.when(createUserUseCase.execute(domain)).thenReturn(domain);
        Mockito.when(userDTOMapper.toResponse(domain))
                .thenCallRealMethod(); // se o mapper for simples

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.login").value("login123"))
                .andExpect(jsonPath("$.document").value("39053344705"));
    }

    @Test
    void shouldFindUserByDocument() throws Exception {
        UserDomain domain = new UserDomain(
                UUID.randomUUID(),
                "Nome",
                "login",
                "123",
                "teste@email.com",
                "CLIENT",
                "12345678901"
        );

        Mockito.when(findByDocumentUseCase.execute("12345678901"))
                .thenReturn(domain);

        Mockito.when(userDTOMapper.toResponse(domain))
                .thenCallRealMethod();

        mockMvc.perform(get("/users/12345678901/document"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("login"));
    }

    @Test
    void shouldDeleteUser() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/users/{id}", id))
                .andExpect(status().isNoContent());

        Mockito.verify(deleteUserUseCase).execute(id);
    }

    @Test
    void shouldUpdateUser() throws Exception {
        UUID id = UUID.randomUUID();

        UpdateUserRequest request = new UpdateUserRequest(
                "Novo Nome",
                "12345678901",
                RoleEnum.ADMIN

        );

        UserDomain updated = new UserDomain(
                id,
                "Novo Nome",
                "login123",
                "senha",
                "novo@email.com",
                "ADMIN",
                "12345678901"
        );

        Mockito.when(updateUserUseCase.execute(id, request))
                .thenReturn(updated);

        Mockito.when(userDTOMapper.toResponse(updated))
                .thenCallRealMethod();

        mockMvc.perform(put("/users/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Novo Nome"));
    }
}
