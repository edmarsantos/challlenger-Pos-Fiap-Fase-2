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
import soat_fiap.siaes.interfaces.vehicle.dto.CreateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.UpdateVehicleRequest;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class VehicleIntegrationTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        private static String createdVehicleId;

        @Test
        @Order(1)
        void shouldCreateVehicle() throws Exception {
                CreateVehicleRequest request = new CreateVehicleRequest(
                                "ABC1234",
                                "Toyota",
                                "Corolla",
                                2024);

                MvcResult result = mockMvc.perform(post("/vehicles")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").exists())
                                .andExpect(jsonPath("$.plate").value("ABC1234"))
                                .andReturn();

                String response = result.getResponse().getContentAsString();
                createdVehicleId = objectMapper.readTree(response).get("id").asText();
        }

        @Test
        @Order(2)
        void shouldFindVehicleByPlate() throws Exception {
                mockMvc.perform(get("/vehicles/plate/{plate}", "ABC1234"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.brand").value("Toyota"));
        }

        @Test
        @Order(3)
        void shouldFindVehicleById() throws Exception {
                mockMvc.perform(get("/vehicles/{id}", createdVehicleId))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.model").value("Corolla"));
        }

        @Test
        @Order(4)
        void shouldFindAllVehicles() throws Exception {
                mockMvc.perform(get("/vehicles")
                                .param("page", "0")
                                .param("size", "10"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.content").isArray())
                                .andExpect(jsonPath("$.content", hasSize(1)));
        }

        @Test
        @Order(5)
        void shouldUpdateVehicle() throws Exception {
                UpdateVehicleRequest request = new UpdateVehicleRequest(
                                "ABC1234",
                                "Honda",
                                "Civic",
                                2025
                );

                mockMvc.perform(put("/vehicles/{id}", createdVehicleId)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.brand").value("Honda"))
                                .andExpect(jsonPath("$.model").value("Civic"))
                                .andExpect(jsonPath("$.year").value(2025));
        }

        @Test
        @Order(6)
        void shouldDeleteVehicle() throws Exception {
                mockMvc.perform(delete("/vehicles/{id}", createdVehicleId))
                                .andExpect(status().isNoContent());

                mockMvc.perform(get("/vehicles/{id}", createdVehicleId))
                                .andExpect(status().isNotFound());
        }
}
