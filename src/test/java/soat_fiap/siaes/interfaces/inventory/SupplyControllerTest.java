package soat_fiap.siaes.interfaces.inventory;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.inventory.supply.*;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.interfaces.inventory.dto.supply.CreateSupplyRequest;
import soat_fiap.siaes.interfaces.inventory.dto.supply.UpdateSupplyAvailableRequest;
import soat_fiap.siaes.interfaces.inventory.dto.supply.UpdateSupplyRequest;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
class SupplyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreateSupplyUseCase createSupplyUseCase;
    @MockitoBean
    private ListSupplyUseCase listSupplyUseCase;
    @MockitoBean
    private GetSupplyByIdUseCase getSupplyByIdUseCase;
    @MockitoBean
    private UpdateSupplyUseCase updateSupplyUseCase;
    @MockitoBean
    private DeleteSupplyUseCase deleteSupplyUseCase;
    @MockitoBean
    private UpdateSupplyAvailableUseCase updateSupplyAvailabilityUseCase;

    void save_shouldReturnOk() throws Exception {
        var request = new CreateSupplyRequest("Graxa", "Shell", BigDecimal.TEN, UnitMeasure.UNIT, true);
        UUID id = UUID.randomUUID();
        Supply supply = new Supply( "Graxa", BigDecimal.TEN, UnitMeasure.UNIT, "Shell", true);
        ReflectionTestUtils.setField(supply, "id", id);

        when(createSupplyUseCase.execute(anyString(), any(), any(), anyString(), anyBoolean()))
                .thenReturn(supply);

        mockMvc.perform(post("/supply")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Graxa"))
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void findById_shouldReturnSupply() throws Exception {
        UUID id = UUID.randomUUID();
        Supply supply = new Supply("Oleo", BigDecimal.valueOf(50.0), UnitMeasure.LT, "Petrobras", true);
        ReflectionTestUtils.setField(supply, "id", id);

        when(getSupplyByIdUseCase.execute(id)).thenReturn(supply);

        mockMvc.perform(get("/supply/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Oleo"))
                .andExpect(jsonPath("$.supplier").value("Petrobras"));
    }

    @Test
    void findAll_shouldReturnPagedResponse() throws Exception {
        UUID id = UUID.randomUUID();
        Supply supply = new Supply("Estopa", BigDecimal.ONE, UnitMeasure.UNIT, "LimpaTudo", true);
        ReflectionTestUtils.setField(supply, "id", id);

        var pageResponse = new PageResponse<>(List.of(supply), 0, 10, 1L, 1);

        when(listSupplyUseCase.execute(any())).thenReturn(pageResponse);

        mockMvc.perform(get("/supply")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Estopa"));
    }

    @Test
    void update_shouldReturnUpdatedSupply() throws Exception {
        UUID id = UUID.randomUUID();
        var request = new UpdateSupplyRequest("Novo Nome", BigDecimal.TEN, UnitMeasure.UNIT, "Novo Fornecedor", true);

        Supply updated = new Supply("Novo Nome", BigDecimal.TEN, UnitMeasure.UNIT, "Novo Fornecedor", true);
        ReflectionTestUtils.setField(updated, "id", id);

        when(updateSupplyUseCase.execute(eq(id), any())).thenReturn(updated);

        mockMvc.perform(put("/supply/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Novo Nome"));
    }

    @Test
    void updateAvailability_shouldReturnOk() throws Exception {
        UUID id = UUID.randomUUID();
        var request = new UpdateSupplyAvailableRequest(false);

        Supply supply = new Supply("Item", BigDecimal.TEN, UnitMeasure.UNIT, "F", false);
        ReflectionTestUtils.setField(supply, "id", id);

        when(updateSupplyAvailabilityUseCase.execute(eq(id), anyBoolean())).thenReturn(supply);

        mockMvc.perform(patch("/supply/{id}/availability", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available").value(false));
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/supply/{id}", UUID.randomUUID()))
                .andExpect(status().isNoContent());
    }
}
