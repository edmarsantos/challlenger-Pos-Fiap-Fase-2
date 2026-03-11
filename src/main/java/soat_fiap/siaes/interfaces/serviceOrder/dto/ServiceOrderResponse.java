package soat_fiap.siaes.interfaces.serviceOrder.dto;

import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.time.LocalDateTime;
import java.util.List;

public record ServiceOrderResponse(
        String id,
        String vehiclePlate,
        String userName,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Long durationMinutes,
        String orderStatus,
        List<OrderActivityResponse> items
) {
}
