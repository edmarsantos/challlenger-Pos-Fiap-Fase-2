package soat_fiap.siaes.application.gateways.orderActivity;

import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.List;
import java.util.UUID;

public interface OrderActivityGateway {
    OrderActivityDomain findByIdDomain(UUID id);
    OrderActivityResponse findByIdResponse(UUID id);
    void deleteById(UUID id);
    List<OrderActivityResponse> findByServiceOrder(UUID orderId);
    OrderActivityDomain persist(OrderActivityDomain activity);
    boolean existsById(UUID id);
}
