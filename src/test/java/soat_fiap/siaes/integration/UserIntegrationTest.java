package soat_fiap.siaes.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.interfaces.user.dto.CreateUserRequest;
import soat_fiap.siaes.interfaces.user.dto.UpdateUserRequest;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserIntegrationTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        private static String createdUserId;

        @Test
        @Order(1)
        void shouldCreateUser() throws Exception {
                CreateUserRequest request = new CreateUserRequest(
                                "Integration User",
                                "intuser",
                                "password123",
                                "12345678909",
                                "int@test.com");

                MvcResult result = mockMvc.perform(post("/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").exists())
                                .andExpect(jsonPath("$.name").value("Integration User"))
                                .andReturn();


                String response = result.getResponse().getContentAsString();
                createdUserId = objectMapper.readTree(response).get("id").asText();
        }

        @Test
        @Order(2)
        void shouldFindUserByDocument() throws Exception {
                mockMvc.perform(get("/users/{document}/document", "12345678909"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.name").value("Integration User"));
        }

        @Test
        @Order(3)
        void shouldFindAllUsers() throws Exception {
                mockMvc.perform(get("/users")
                                .param("page", "0")
                                .param("size", "10"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.content").isArray())
                                .andExpect(jsonPath("$.content", hasSize(1)));
        }

        @Test
        @Order(4)
        void shouldUpdateUser() throws Exception {
                UpdateUserRequest request = new UpdateUserRequest(
                                "Updated User Name",
                                "12345678909",
                                RoleEnum.COLLABORATOR);

                mockMvc.perform(put("/users/{id}", createdUserId)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.name").value("Updated User Name"))
                                .andExpect(jsonPath("$.role").value("collaborator"));
        }

        @Test
        @Order(5)
        void shouldDeleteUser() throws Exception {
                mockMvc.perform(delete("/users/{id}", createdUserId))
                                .andExpect(status().isNoContent());

                mockMvc.perform(get("/users/{document}/document", "12345678909"))
                                .andExpect(status().isNotFound());
        }
}
