package soat_fiap.siaes.interfaces.serviceOrder;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import soat_fiap.siaes.application.useCase.serviceOrder.ApproveOrRejectByTokenUseCase;
import soat_fiap.siaes.application.useCase.serviceOrder.FindOrderByTokenUseCase;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = soat_fiap.siaes.SiaesApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "CLIENT")
class ServiceOrderClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FindOrderByTokenUseCase findOrderByTokenUseCase;

    @MockitoBean
    private ApproveOrRejectByTokenUseCase approveOrRejectByTokenUseCase;

    @Test
    void shouldShowApprovalPageWithValidToken() throws Exception {
        String token = "valid-token-123";
        UUID orderId = UUID.randomUUID();

        ServiceOrderResponse response = new ServiceOrderResponse(
                orderId.toString(),
                "ABC1234",
                "Test User",
                LocalDateTime.now(),
                null,
                0L,
                "AGUARDANDO_APROVACAO",
                List.of());

        when(findOrderByTokenUseCase.execute(token)).thenReturn(response);

        mockMvc.perform(get("/client/service-orders/approval")
                .param("token", token))
                .andExpect(status().isOk())
                .andExpect(view().name("approval"))
                .andExpect(model().attributeExists("order"))
                .andExpect(model().attribute("token", token))
                .andExpect(model().attributeExists("grandTotal"));

        verify(findOrderByTokenUseCase).execute(token);
    }

    @Test
    void shouldShowErrorPageWhenTokenIsInvalid() throws Exception {
        String invalidToken = "invalid-token";

        when(findOrderByTokenUseCase.execute(invalidToken))
                .thenThrow(new IllegalArgumentException("Token inválido"));

        mockMvc.perform(get("/client/service-orders/approval")
                .param("token", invalidToken))
                .andExpect(status().isOk())
                .andExpect(view().name("approval-confirmation"))
                .andExpect(model().attributeExists("errorMessage"));

        verify(findOrderByTokenUseCase).execute(invalidToken);
    }

    @Test
    void shouldShowErrorPageWhenTokenIsExpired() throws Exception {
        String expiredToken = "expired-token";

        when(findOrderByTokenUseCase.execute(expiredToken))
                .thenThrow(new IllegalStateException("Token expirado"));

        mockMvc.perform(get("/client/service-orders/approval")
                .param("token", expiredToken))
                .andExpect(status().isOk())
                .andExpect(view().name("approval-confirmation"))
                .andExpect(model().attributeExists("errorMessage"));

        verify(findOrderByTokenUseCase).execute(expiredToken);
    }

    @Test
    void shouldApproveServiceOrderSuccessfully() throws Exception {
        String token = "approval-token";
        ServiceOrderResponse response = new ServiceOrderResponse(
                UUID.randomUUID().toString(),
                "XYZ9876",
                "Approved User",
                LocalDateTime.now(),
                null,
                0L,
                "APROVADO_CLIENTE",
                List.of());

        when(approveOrRejectByTokenUseCase.execute(eq(token), any(ServiceOrderStatus.class)))
                .thenReturn(response);

        mockMvc.perform(post("/client/service-orders/decision")
                .param("token", token)
                .param("status", "APROVADO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/client/service-orders/confirmation"))
                .andExpect(flash().attributeExists("successMessage"))
                .andExpect(flash().attribute("successMessage", "Ordem de serviço aprovada com sucesso!"));

        verify(approveOrRejectByTokenUseCase).execute(token, ServiceOrderStatus.APROVADO_CLIENTE);
    }

    @Test
    void shouldRejectServiceOrderSuccessfully() throws Exception {
        String token = "rejection-token";
        ServiceOrderResponse response = new ServiceOrderResponse(
                UUID.randomUUID().toString(),
                "DEF4567",
                "Rejected User",
                LocalDateTime.now(),
                null,
                0L,
                "REPROVADO_CLIENTE",
                List.of());

        when(approveOrRejectByTokenUseCase.execute(eq(token), any(ServiceOrderStatus.class)))
                .thenReturn(response);

        mockMvc.perform(post("/client/service-orders/decision")
                .param("token", token)
                .param("status", "REPROVADO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/client/service-orders/confirmation"))
                .andExpect(flash().attributeExists("successMessage"))
                .andExpect(flash().attribute("successMessage", "Ordem de serviço reprovada com sucesso!"));

        verify(approveOrRejectByTokenUseCase).execute(token, ServiceOrderStatus.REPROVADO_CLIENTE);
    }

    @Test
    void shouldHandleInvalidStatusInDecision() throws Exception {
        String token = "invalid-status-token";

        mockMvc.perform(post("/client/service-orders/decision")
                .param("token", token)
                .param("status", "INVALID_STATUS"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/client/service-orders/confirmation"))
                .andExpect(flash().attributeExists("errorMessage"));

        verify(approveOrRejectByTokenUseCase, never()).execute(any(), any());
    }

    @Test
    void shouldHandleExceptionDuringApproval() throws Exception {
        String token = "exception-token";

        when(approveOrRejectByTokenUseCase.execute(eq(token), any(ServiceOrderStatus.class)))
                .thenThrow(new RuntimeException("Database error"));

        mockMvc.perform(post("/client/service-orders/decision")
                .param("token", token)
                .param("status", "APROVADO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/client/service-orders/confirmation"))
                .andExpect(flash().attributeExists("errorMessage"));

        verify(approveOrRejectByTokenUseCase).execute(token, ServiceOrderStatus.APROVADO_CLIENTE);
    }

    @Test
    void shouldShowConfirmationPage() throws Exception {
        mockMvc.perform(get("/client/service-orders/confirmation"))
                .andExpect(status().isOk())
                .andExpect(view().name("approval-confirmation"));
    }

    @Test
    void shouldCalculateGrandTotalCorrectly() throws Exception {
        String token = "grand-total-token";
        UUID orderId = UUID.randomUUID();

        ServiceOrderResponse response = new ServiceOrderResponse(
                orderId.toString(),
                "GHI7890",
                "Total Test User",
                LocalDateTime.now(),
                null,
                0L,
                "AGUARDANDO_APROVACAO",
                List.of());

        when(findOrderByTokenUseCase.execute(token)).thenReturn(response);

        mockMvc.perform(get("/client/service-orders/approval")
                .param("token", token))
                .andExpect(status().isOk())
                .andExpect(view().name("approval"))
                .andExpect(model().attributeExists("grandTotal"));

        verify(findOrderByTokenUseCase).execute(token);
    }

    @Test
    void shouldAcceptAlternativeStatusFormats() throws Exception {
        String token = "format-token";
        ServiceOrderResponse response = new ServiceOrderResponse(
                UUID.randomUUID().toString(),
                "FMT1234",
                "Format User",
                LocalDateTime.now(),
                null,
                0L,
                "APROVADO_CLIENTE",
                List.of());

        when(approveOrRejectByTokenUseCase.execute(eq(token), any(ServiceOrderStatus.class)))
                .thenReturn(response);

        mockMvc.perform(post("/client/service-orders/decision")
                .param("token", token)
                .param("status", "APROVADO_CLIENTE"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/client/service-orders/confirmation"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(approveOrRejectByTokenUseCase).execute(token, ServiceOrderStatus.APROVADO_CLIENTE);
    }
}
