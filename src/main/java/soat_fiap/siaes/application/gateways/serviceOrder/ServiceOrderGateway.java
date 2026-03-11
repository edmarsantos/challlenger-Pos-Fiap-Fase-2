package soat_fiap.siaes.application.gateways.serviceOrder;

import soat_fiap.siaes.application.useCase.serviceOrder.ServiceOrderStockItemDTO;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;



import java.util.List;
import java.util.UUID;

public interface ServiceOrderGateway {
    PageResponse<ServiceOrderResponse> findAll(int page, int size);
    ServiceOrderResponse findByIdResponse(UUID id);
    PageResponse<ServiceOrderResponse> findByUserDocumentValue(String cpfCnpj, int page, int size);
    PageResponse<ServiceOrderResponse> findByUserId(UUID userId, int page, int size);
    PageResponse<ServiceOrderResponse> findByVehicleId(UUID vehicleId, int page, int size);
    PageResponse<ServiceOrderResponse> findByVehiclePlateIgnoreCase(String plate, int page, int size);
    PageResponse<ServiceOrderResponse> findAllMe(int page, int size);
    ServiceOrderDomain persist(ServiceOrderDomain serviceOrderDomain);
    boolean existsById(UUID uuid);
    void deleteById(UUID id);
    void updateStatus(ServiceOrderDomain serviceOrder);
    ServiceOrderDomain findByIdDomain(UUID id);
    List<ServiceOrderStockItemDTO> loadStockItems(UUID serviceOrderId);
    ServiceOrderResponse findByIdResponseForce(UUID id);
    ServiceOrderEntity findByIdEntity(UUID id);
    ServiceOrderEntity findEntityById(UUID id);


}
