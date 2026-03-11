package soat_fiap.siaes.interfaces.serviceOrder;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.serviceOrder.*;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderRequest;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

@RestController
@RequestMapping("/service-orders")
@SecurityRequirement(name = "bearer-key")
@RequiredArgsConstructor
@Tag(name = "Service Order")
public class ServiceOrderController {
    private final FindAllServiceOrderUseCase findAllServiceOrderUseCase;
    private final FindByIdServiceOrderUseCase findByIdServiceOrderUseCase;
    private final FindByUserDocumentServiceOrderUseCase findByUserDocumentServiceOrderUseCase;
    private final FindByUserIdServiceOrderUseCase findByUserIdServiceOrderUseCase;
    private final FindByVehicleIdServiceOrderUseCase findByVehicleIdServiceOrderUseCase;
    private final FindByVehiclePlaceServiceOrderUseCase findByVehiclePlaceServiceOrderUseCase;
    private final FindAllMeServiceOrderUseCase findAllMeServiceOrderUseCase;
    private final CreateServiceOrderUseCase createServiceOrderUseCase;
    private final DeleteServiceOrderUseCase deleteServiceOrderUseCase;
    private final UpdateStatusServiceOrderUseCase updateStatusServiceOrderUseCase;

    @GetMapping
    public ResponseEntity<PageResponse<ServiceOrderResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(findAllServiceOrderUseCase.execute(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOrderResponse> findById(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(findByIdServiceOrderUseCase.execute(id));
    }

    @GetMapping("/user/document/{cpfCnpj}")
    public ResponseEntity<PageResponse<ServiceOrderResponse>> getByUserDocument(
            @PathVariable String cpfCnpj,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    )
    {
        return ResponseEntity.ok(findByUserDocumentServiceOrderUseCase.execute(cpfCnpj, page, size));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<PageResponse<ServiceOrderResponse>> findByUser(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(findByUserIdServiceOrderUseCase.execute(userId, page, size));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<PageResponse<ServiceOrderResponse>> getByVehicleId(
            @PathVariable UUID vehicleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(findByVehicleIdServiceOrderUseCase.execute(vehicleId, page, size));
    }

    @GetMapping("/vehicle/plate/{plate}")
    public ResponseEntity<PageResponse<ServiceOrderResponse>> getByVehiclePlate(
            @PathVariable String plate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(findByVehiclePlaceServiceOrderUseCase.execute(plate, page, size));
    }

    @GetMapping("/client/me")
    public ResponseEntity<PageResponse<ServiceOrderResponse>> findAllMe(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(findAllMeServiceOrderUseCase.execute(page, size));
    }

    @PostMapping
    public ResponseEntity<ServiceOrderResponse> create(@RequestBody ServiceOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createServiceOrderUseCase.execute(request));
    }

    @PatchMapping("/client/status/{id}")
    public ResponseEntity<ServiceOrderResponse> updateStatus(
            @PathVariable UUID id,
            @RequestParam ServiceOrderStatus status
    ) {
        return ResponseEntity.ok(updateStatusServiceOrderUseCase.execute(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteServiceOrderUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
