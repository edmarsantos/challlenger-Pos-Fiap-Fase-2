package soat_fiap.siaes.interfaces.orderItem;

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
import soat_fiap.siaes.application.useCase.orderItem.*;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.CreateOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
public class OrderItemControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        @MockitoBean
        private CreateOrderItemUseCase createOrderItemInteractor;
        @MockitoBean
        private UpdateOrderItemUseCase updateOrderItemInteractor;
        @MockitoBean
        private FindByIdOrderItemUseCase findByIdOrderItemInteractor;
        @MockitoBean
        private DeleteOrderItemUseCase deleteOrderItemInteractor;
        @MockitoBean
        private FindAllByOrderUseCase findAllByOrderActivity;
        @MockitoBean
        private FindAllOrderItemlUseCase findAllInteractor;

        @Test
        void shouldFindAll() throws Exception {
                PageResponse<OrderItemResponse> pageResponse = new PageResponse<>(
                                Collections.emptyList(), 0, 10, 0, 0);
                when(findAllInteractor.execute(anyInt(), anyInt())).thenReturn(pageResponse);

                mockMvc.perform(get("/order-items"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.content").isArray());
        }

        @Test
        void shouldFindById() throws Exception {
                UUID id = UUID.randomUUID();
                OrderItemResponse response = new OrderItemResponse(id, "123", "Part Name", 1, BigDecimal.TEN,
                                BigDecimal.TEN);
                when(findByIdOrderItemInteractor.execute(id)).thenReturn(response);

                mockMvc.perform(get("/order-items/{id}", id))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(id.toString()));
        }

        @Test
        void shouldFindByOrderActivity() throws Exception {
                UUID itemId = UUID.randomUUID();
                when(findAllByOrderActivity.execute(itemId)).thenReturn(Collections.emptyList());

                mockMvc.perform(get("/order-items/item/{itemId}", itemId))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$").isArray());
        }

        @Test
        void shouldCreate() throws Exception {
                AddOrderItemRequest request = new AddOrderItemRequest(UUID.randomUUID(), UUID.randomUUID(), 1);
                OrderItemResponse response = new OrderItemResponse(UUID.randomUUID(), "123", "Part Name", 1,
                                BigDecimal.TEN, BigDecimal.TEN);
                when(createOrderItemInteractor.execute(any(AddOrderItemRequest.class))).thenReturn(response);

                mockMvc.perform(post("/order-items")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").isNotEmpty());
        }

        @Test
        void shouldUpdate() throws Exception {
                UUID id = UUID.randomUUID();
                CreateOrderItemRequest request = new CreateOrderItemRequest(UUID.randomUUID(), 2);
                OrderItemResponse response = new OrderItemResponse(id, "123", "Part Name", 2, BigDecimal.TEN,
                                BigDecimal.valueOf(20.0));
                when(updateOrderItemInteractor.execute(any(UUID.class), any(CreateOrderItemRequest.class)))
                                .thenReturn(response);

                mockMvc.perform(put("/order-items/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.quantity").value(2));
        }

        @Test
        void shouldDelete() throws Exception {
                UUID id = UUID.randomUUID();
                doNothing().when(deleteOrderItemInteractor).execute(id);

                mockMvc.perform(delete("/order-items/{id}", id))
                                .andExpect(status().isNoContent());
        }
}
