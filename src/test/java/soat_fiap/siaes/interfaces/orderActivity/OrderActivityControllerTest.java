package soat_fiap.siaes.interfaces.orderActivity;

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
import soat_fiap.siaes.application.useCase.orderActivity.*;
import soat_fiap.siaes.interfaces.orderActivity.dto.AddOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;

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
public class OrderActivityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private FindByIdOrderActivityUseCase findByIdOrderActivityUseCase;
    @MockitoBean
    private DeleteOrderActivityUseCase deleteOrderActivityUseCase;
    @MockitoBean
    private FindByServiceOrderIdUseCase findByServiceOrder;
    @MockitoBean
    private CreateOrderActivityUseCase createOrderActivityUseCase;
    @MockitoBean
    private UpdateOrderActivityUseCase updateOrderActivityUseCase;

    @Test
    void shouldGetByOrder() throws Exception {
        UUID orderId = UUID.randomUUID();
        when(findByServiceOrder.execute(orderId)).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/order-activities/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void shouldGetById() throws Exception {
        UUID id = UUID.randomUUID();
        ServiceLaborResponse labor = new ServiceLaborResponse(UUID.randomUUID().toString(), "Labor", BigDecimal.TEN);
        OrderActivityResponse response = new OrderActivityResponse(id, labor, Collections.emptyList());
        when(findByIdOrderActivityUseCase.execute(id)).thenReturn(response);

        mockMvc.perform(get("/order-activities/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void shouldCreate() throws Exception {
        AddOrderActivityRequest request = new AddOrderActivityRequest(UUID.randomUUID(), UUID.randomUUID(),
                Collections.emptyList());
        ServiceLaborResponse labor = new ServiceLaborResponse(UUID.randomUUID().toString(), "Labor", BigDecimal.TEN);
        OrderActivityResponse response = new OrderActivityResponse(UUID.randomUUID(), labor, Collections.emptyList());
        when(createOrderActivityUseCase.execute(any(AddOrderActivityRequest.class))).thenReturn(response);

        mockMvc.perform(post("/order-activities")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void shouldUpdate() throws Exception {
        UUID id = UUID.randomUUID();
        AddOrderActivityRequest request = new AddOrderActivityRequest(UUID.randomUUID(), UUID.randomUUID(),
                Collections.emptyList());
        ServiceLaborResponse labor = new ServiceLaborResponse(UUID.randomUUID().toString(), "Labor", BigDecimal.TEN);
        OrderActivityResponse response = new OrderActivityResponse(id, labor, Collections.emptyList());
        when(updateOrderActivityUseCase.execute(eq(id), any(AddOrderActivityRequest.class))).thenReturn(response);

        mockMvc.perform(put("/order-activities/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void shouldDelete() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(deleteOrderActivityUseCase).execute(id);

        mockMvc.perform(delete("/order-activities/{id}", id))
                .andExpect(status().isNoContent());
    }
}
