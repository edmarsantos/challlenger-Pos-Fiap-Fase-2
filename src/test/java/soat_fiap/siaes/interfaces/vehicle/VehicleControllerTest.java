package soat_fiap.siaes.interfaces.vehicle;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.vehicle.*;
import soat_fiap.siaes.interfaces.vehicle.dto.CreateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.UpdateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
class VehicleControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreateVehicleUseCase createVehicleUseCase;

    @MockitoBean
    private DeleteVehicleUseCase deleteVehicleUseCase;

    @MockitoBean
    private UpdateVehicleUseCase updateVehicleUseCase;

    @MockitoBean
    private FindByIdVehicleUseCase findByIdVehicleUseCase;

    @MockitoBean
    private FindAllVehicleUseCase findAllVehicleUseCase;

    @MockitoBean
    private FindByPlateVehicleUseCase findByPlateVehicleUseCase;


    private VehicleResponse sampleResponse() {
        return new VehicleResponse(
                UUID.randomUUID(),
                "ABC1234",
                "Toyota",
                "Corolla",
                2022
        );
    }

    @Test
    void shouldFindAllVehicles() throws Exception {
        PageResponse<VehicleResponse> page =
                new PageResponse<>(List.of(sampleResponse()), 0, 10, 1, 1);

        when(findAllVehicleUseCase.execute(0, 10)).thenReturn(page);

        mockMvc.perform(get("/vehicles")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].plate").value("ABC1234"));
    }

    @Test
    void shouldFindVehicleById() throws Exception {
        UUID id = UUID.randomUUID();
        when(findByIdVehicleUseCase.execute(id)).thenReturn(sampleResponse());

        mockMvc.perform(get("/vehicles/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.plate").value("ABC1234"));
    }

    @Test
    void shouldFindVehicleByPlate() throws Exception {
        when(findByPlateVehicleUseCase.execute("ABC1234"))
                .thenReturn(sampleResponse());

        mockMvc.perform(get("/vehicles/plate/{plate}", "ABC1234"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brand").value("Toyota"));
    }

    @Test
    void shouldCreateVehicle() throws Exception {
        VehicleResponse response = sampleResponse();

        when(createVehicleUseCase.execute(any()))
                .thenReturn(response);

        CreateVehicleRequest request =
                new CreateVehicleRequest("ABC-1234", "Toyota", "Corolla", 2022);

        mockMvc.perform(post("/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.plate").value("ABC1234"));
    }

    @Test
    void shouldUpdateVehicle() throws Exception {
        UUID id = UUID.randomUUID();

        when(updateVehicleUseCase.execute(any(), any()))
                .thenReturn(sampleResponse());

        UpdateVehicleRequest request =
                new UpdateVehicleRequest("ABC-1234", "Toyota", "Corolla", 2023);

        mockMvc.perform(put("/vehicles/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.year").value(2022)); // conforme mock
    }

    @Test
    void shouldDeleteVehicleById() throws Exception {
        doNothing().when(deleteVehicleUseCase).execute(any());

        mockMvc.perform(delete("/vehicles/{id}", UUID.randomUUID()))
                .andExpect(status().isNoContent());
    }

}
