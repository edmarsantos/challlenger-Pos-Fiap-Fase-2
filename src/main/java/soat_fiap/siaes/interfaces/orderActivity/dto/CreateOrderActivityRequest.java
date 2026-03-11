package soat_fiap.siaes.interfaces.orderActivity.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import soat_fiap.siaes.interfaces.orderItem.dto.CreateOrderItemRequest;

import java.util.List;
import java.util.UUID;

public record CreateOrderActivityRequest(
        @NotNull(message = "O ID do serviço de mão de obra é obrigatório")
        UUID serviceLaborId,
        @Valid
        @NotNull
        List<CreateOrderItemRequest> items
) {
}
