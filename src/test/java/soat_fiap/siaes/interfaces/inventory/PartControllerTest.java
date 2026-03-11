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
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.inventory.part.*;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.interfaces.inventory.dto.part.CreatePartRequest;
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
class PartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreatePartUseCase createUseCase;
    @MockitoBean
    private UpdatePartUseCase updateUseCase;
    @MockitoBean
    private GetPartByIdUseCase getByIdUseCase;
    @MockitoBean
    private ListPartsUseCase listUseCase;
    @MockitoBean
    private DeletePartUseCase deleteUseCase;
    @MockitoBean
    private AddStockUseCase addStockUseCase;
    @MockitoBean
    private AdjustStockUseCase adjustStockUseCase;
    @MockitoBean
    private ProcessStockOperationUseCase processStockOperationUseCase;
    @MockitoBean
    private ListBelowMinimumStockUseCase listBelowMinUseCase;

    @Test
    void save_shouldReturnCreated() throws Exception {

        var request = new CreatePartRequest(10, "EAN123", "Bosch", 2,"Filtro", BigDecimal.TEN,    UnitMeasure.UNIT,  0 );
        Part part = new Part(UUID.randomUUID()); // Mock do retorno

        when(createUseCase.execute(any())).thenReturn(part);

        mockMvc.perform(post("/parts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void findById_shouldReturnOk() throws Exception {
        UUID id = UUID.randomUUID();
        Part part = new Part(id);
        part.updatePartData("Filtro", BigDecimal.TEN, UnitMeasure.UNIT, 10, 0, 2, "EAN", "Bosch");

        when(getByIdUseCase.execute(any(UUID.class))).thenReturn(part);

        mockMvc.perform(get("/parts/{id}", id))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Filtro"));
    }

    @Test
    void findAll_shouldReturnPagedResponse() throws Exception {
        var pageResponse = new PageResponse<>(List.of(new Part(UUID.randomUUID())), 0, 10, 1L, 1);

        when(listUseCase.execute(any())).thenReturn(pageResponse);

        mockMvc.perform(get("/parts")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/parts/{id}", id))
                .andExpect(status().isNoContent());
    }

    @Test
    void addStock_shouldReturnOk() throws Exception {
        UUID id = UUID.randomUUID();

        String json = "{\"quantity\": 5}";

        when(addStockUseCase.execute(eq(id), anyInt())).thenReturn(new Part(id));

        mockMvc.perform(patch("/parts/{id}/stock/add", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());
    }
}
