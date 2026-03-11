package soat_fiap.siaes.application.gateways.vechicle;


import soat_fiap.siaes.domain.vehicle.VehicleDomain;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

public interface VehicleGateway {
    VehicleResponse persist(VehicleDomain domain);
    boolean existsByPlate(String plate);
    boolean existsById(UUID id);
    boolean existsByPlateAndIdNot(String plate, UUID id);
    void deleteById(UUID id);
    VehicleResponse findByIdResponse(UUID id);
    PageResponse<VehicleResponse> findAll(int page, int size);
    VehicleResponse findByPlate(String plate);
}
