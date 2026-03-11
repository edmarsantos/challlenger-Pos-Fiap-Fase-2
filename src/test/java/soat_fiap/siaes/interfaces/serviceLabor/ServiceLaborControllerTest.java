package soat_fiap.siaes.interfaces.serviceLabor;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.serviceLabor.*;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborRequest;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
class ServiceLaborControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreateServiceLaborUseCase createServiceLaborUseCase;

    @MockitoBean
    private FindAllServiceLaborUseCase findAllServiceLaborUseCase;

    @MockitoBean
    private FindByIdServiceLaborUseCase findByIdServiceLaborUseCase;

    @MockitoBean
    private UpdateServiceLaborUseCase updateServiceLaborUseCase;

    @MockitoBean
    private DeleteServiceLaborUseCase deleteServiceLaborUseCase;

    @Test
    void shouldCreateServiceLabor() throws Exception {
        ServiceLaborRequest request = new ServiceLaborRequest("Desc", BigDecimal.TEN);
        ServiceLaborResponse response = new ServiceLaborResponse(UUID.randomUUID().toString(), "Desc", BigDecimal.TEN);

        when(createServiceLaborUseCase.execute(any(ServiceLaborDomain.class))).thenReturn(response);

        mockMvc.perform(post("/service-labor")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.description").value("Desc"));
    }

    @Test
    void shouldFindAll() throws Exception {
        PageResponse<ServiceLaborResponse> pageResponse = new PageResponse<>(Collections.emptyList(), 0, 10, 0, 0);
        when(findAllServiceLaborUseCase.execute(0, 10)).thenReturn(pageResponse);

        mockMvc.perform(get("/service-labor")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void shouldFindById() throws Exception {
        UUID id = UUID.randomUUID();
        ServiceLaborResponse response = new ServiceLaborResponse(id.toString(), "Desc", BigDecimal.TEN);

        when(findByIdServiceLaborUseCase.execute(id)).thenReturn(response);

        mockMvc.perform(get("/service-labor/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void shouldUpdate() throws Exception {
        UUID id = UUID.randomUUID();
        ServiceLaborRequest request = new ServiceLaborRequest("Updated Desc", BigDecimal.TEN);
        ServiceLaborResponse response = new ServiceLaborResponse(id.toString(), "Updated Desc", BigDecimal.TEN);

        when(updateServiceLaborUseCase.execute(any(ServiceLaborDomain.class))).thenReturn(response);

        mockMvc.perform(put("/service-labor/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Updated Desc"));
    }

    @Test
    void shouldDelete() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(deleteServiceLaborUseCase).execute(id);

        mockMvc.perform(delete("/service-labor/{id}", id))
                .andExpect(status().isNoContent());
    }
}
