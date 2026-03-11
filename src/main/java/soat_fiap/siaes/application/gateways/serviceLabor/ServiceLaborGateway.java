package soat_fiap.siaes.application.gateways.serviceLabor;

import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

public interface ServiceLaborGateway {
    boolean existsByDescription(String description);
    ServiceLaborResponse persist(ServiceLaborDomain domain);
    boolean existsById(UUID id);
    void deleteById(UUID id);
    boolean existsByDescriptionAndIdNot(String description, UUID id);
    ServiceLaborResponse findByIdResponse(UUID id);
    PageResponse<ServiceLaborResponse> findAll(int page, int size);
}
