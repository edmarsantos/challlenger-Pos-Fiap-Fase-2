package soat_fiap.siaes.interfaces.serviceOrder;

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
import soat_fiap.siaes.application.useCase.serviceOrder.*;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderRequest;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "ADMIN")
public class ServiceOrderControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        @MockitoBean
        private FindAllServiceOrderUseCase findAllServiceOrderUseCase;
        @MockitoBean
        private FindByIdServiceOrderUseCase findByIdServiceOrderUseCase;
        @MockitoBean
        private FindByUserDocumentServiceOrderUseCase findByUserDocumentServiceOrderUseCase;
        @MockitoBean
        private FindByUserIdServiceOrderUseCase findByUserIdServiceOrderUseCase;
        @MockitoBean
        private FindByVehicleIdServiceOrderUseCase findByVehicleIdServiceOrderUseCase;
        @MockitoBean
        private FindByVehiclePlaceServiceOrderUseCase findByVehiclePlaceServiceOrderUseCase;
        @MockitoBean
        private FindAllMeServiceOrderUseCase findAllMeServiceOrderUseCase;
        @MockitoBean
        private CreateServiceOrderUseCase createServiceOrderUseCase;
        @MockitoBean
        private DeleteServiceOrderUseCase deleteServiceOrderUseCase;
        @MockitoBean
        private UpdateStatusServiceOrderUseCase updateStatusServiceOrderUseCase;

        @Test
        void shouldFindAll() throws Exception {
                PageResponse<ServiceOrderResponse> pageResponse = new PageResponse<>(
                                Collections.emptyList(), 0, 10, 0, 0);
                when(findAllServiceOrderUseCase.execute(anyInt(), anyInt())).thenReturn(pageResponse);

                mockMvc.perform(get("/service-orders"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.content").isArray());
        }

        @Test
        void shouldFindById() throws Exception {
                UUID id = UUID.randomUUID();
                ServiceOrderResponse response = new ServiceOrderResponse(id.toString(), "ABC1234", "User Name", null,
                                null, null, "RECEBIDA", Collections.emptyList());
                when(findByIdServiceOrderUseCase.execute(id)).thenReturn(response);

                mockMvc.perform(get("/service-orders/{id}", id))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(id.toString()));
        }

        @Test
        void shouldCreate() throws Exception {
                ServiceOrderRequest request = new ServiceOrderRequest("ABC1234", "12345678901",
                                Collections.emptyList());
                ServiceOrderResponse response = new ServiceOrderResponse(UUID.randomUUID().toString(), "ABC1234",
                                "User Name", null, null, null, "RECEBIDA", Collections.emptyList());
                when(createServiceOrderUseCase.execute(any(ServiceOrderRequest.class))).thenReturn(response);

                mockMvc.perform(post("/service-orders")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").isNotEmpty());
        }

        @Test
        void shouldDelete() throws Exception {
                UUID id = UUID.randomUUID();
                doNothing().when(deleteServiceOrderUseCase).execute(id);

                mockMvc.perform(delete("/service-orders/{id}", id))
                                .andExpect(status().isNoContent());
        }

        @Test
        void shouldUpdateStatus() throws Exception {
                UUID id = UUID.randomUUID();
                ServiceOrderResponse response = new ServiceOrderResponse(id.toString(), "ABC1234", "User Name", null,
                                null, null, "FINALIZADA", Collections.emptyList());
                when(updateStatusServiceOrderUseCase.execute(any(UUID.class), any(ServiceOrderStatus.class)))
                                .thenReturn(response);

                mockMvc.perform(patch("/service-orders/client/status/{id}", id)
                                .param("status", "FINALIZADA"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.orderStatus").value("FINALIZADA"));
        }

        @Test
        void shouldFindByUserDocument() throws Exception {
                PageResponse<ServiceOrderResponse> pageResponse = new PageResponse<>(Collections.emptyList(), 0, 10, 0,
                                0);
                when(findByUserDocumentServiceOrderUseCase.execute(anyString(), anyInt(), anyInt()))
                                .thenReturn(pageResponse);

                mockMvc.perform(get("/service-orders/user/document/{document}", "12345678901"))
                                .andExpect(status().isOk());
        }
}
