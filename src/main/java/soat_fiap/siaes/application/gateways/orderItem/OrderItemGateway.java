package soat_fiap.siaes.application.gateways.orderItem;

import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

public interface OrderItemGateway {
    OrderItemResponse persist(OrderItemDomain orderItem);
    OrderItemResponse findByIdResponse(UUID id);
    OrderItemDomain findByIdDomain(UUID id);
    void deleteById(UUID id);
    List<OrderItemResponse> findAllByOrderActivityId(UUID orderActivityId);
    PageResponse<OrderItemResponse> findAll(int page, int size);
}
