package soat_fiap.siaes.interfaces.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.ListStockMovementsByPartUseCase;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.ListStockMovementsUseCase;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
class StockMovementControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ListStockMovementsUseCase listAllUseCase;

    @MockitoBean
    private ListStockMovementsByPartUseCase listByPartUseCase;

    @Test
    void findAll_shouldReturnPagedMovements() throws Exception {

        UUID movementId = UUID.randomUUID();
        StockMovement movement = createMockMovement(movementId);
        var pageResponse = new PageResponse<>(List.of(movement), 0, 10, 1L, 1);

        when(listAllUseCase.execute(any())).thenReturn(pageResponse);

        mockMvc.perform(get("/stock-movements")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(movementId.toString()))
                .andExpect(jsonPath("$.content[0].quantity").value(10));
    }

    @Test
    void findByPart_shouldReturnPagedMovements() throws Exception {

        UUID partId = UUID.randomUUID();
        UUID movementId = UUID.randomUUID();
        StockMovement movement = createMockMovement(movementId);
        var pageResponse = new PageResponse<>(List.of(movement), 0, 10, 1L, 1);

        when(listByPartUseCase.execute(eq(partId), any())).thenReturn(pageResponse);

        mockMvc.perform(get("/stock-movements/part/{partId}", partId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(movementId.toString()));
    }

    private StockMovement createMockMovement(UUID id) {
        StockMovement movement = new StockMovement( UUID.randomUUID(),  MovementType.ENTRADA,10,100, 110,   new BigDecimal("50.0"),    UUID.randomUUID());
        ReflectionTestUtils.setField(movement, "id", id);
        return movement;
    }
}