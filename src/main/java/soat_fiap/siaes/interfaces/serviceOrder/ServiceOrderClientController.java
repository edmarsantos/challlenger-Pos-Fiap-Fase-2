package soat_fiap.siaes.interfaces.serviceOrder;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import soat_fiap.siaes.application.useCase.serviceOrder.ApproveOrRejectByTokenUseCase;
import soat_fiap.siaes.application.useCase.serviceOrder.FindOrderByTokenUseCase;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;

import java.math.BigDecimal;

@Controller
@RequestMapping("/client/service-orders")
@RequiredArgsConstructor
public class ServiceOrderClientController {

    private final FindOrderByTokenUseCase findOrderByTokenUseCase;
    private final ApproveOrRejectByTokenUseCase approveOrRejectByTokenUseCase;

    @GetMapping("/approval")
    public String showApprovalPage(@RequestParam("token") String token, Model model) {
        try {
            ServiceOrderResponse order = findOrderByTokenUseCase.execute(token);

            model.addAttribute("order", order);
            model.addAttribute("token", token);
            model.addAttribute("grandTotal", calculateGrandTotalSafe(order));

            return "approval";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "approval-confirmation";
        }
    }

    @PostMapping("/decision")
    public String decision(
            @RequestParam("token") String token,
            @RequestParam("status") String status,
            RedirectAttributes redirectAttributes
    ) {
        try {
            ServiceOrderStatus newStatus = parseClientDecision(status);

            approveOrRejectByTokenUseCase.execute(token, newStatus);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    newStatus == ServiceOrderStatus.APROVADO_CLIENTE
                            ? "Ordem de serviço aprovada com sucesso!"
                            : "Ordem de serviço reprovada com sucesso!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/client/service-orders/confirmation";
    }

    @GetMapping("/confirmation")
    public String confirmationPage() {
        return "approval-confirmation";
    }

    private ServiceOrderStatus parseClientDecision(String raw) {
        String norm = raw == null ? "" : raw.trim().toUpperCase();

        return switch (norm) {
            case "APROVADO", "APROVADO_CLIENTE" -> ServiceOrderStatus.APROVADO_CLIENTE;
            case "REPROVADO", "REPROVADO_CLIENTE" -> ServiceOrderStatus.REPROVADO_CLIENTE;
            default -> throw new IllegalArgumentException("Ação inválida.");
        };
    }

    /**
     * Total = soma de (custo do serviço) + soma de (totalPrice dos insumos)
     */
    private BigDecimal calculateGrandTotalSafe(ServiceOrderResponse order) {
        if (order == null || order.items() == null) return BigDecimal.ZERO;

        BigDecimal total = BigDecimal.ZERO;

        for (OrderActivityResponse activity : order.items()) {
            if (activity == null) continue;

            // custo do serviço
            if (activity.serviceLabor() != null && activity.serviceLabor().laborCost() != null) {
                total = total.add(activity.serviceLabor().laborCost());
            }

            // insumos (OrderItemResponse já tem totalPrice)
            if (activity.supplies() != null) {
                for (OrderItemResponse supply : activity.supplies()) {
                    if (supply == null) continue;
                    if (supply.totalPrice() != null) {
                        total = total.add(supply.totalPrice());
                    } else if (supply.unitPrice() != null && supply.quantity() != null) {
                        total = total.add(supply.unitPrice().multiply(BigDecimal.valueOf(supply.quantity())));
                    }
                }
            }
        }

        return total;
    }
}
