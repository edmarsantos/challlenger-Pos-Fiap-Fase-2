package soat_fiap.siaes.interfaces.vehicle;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.vehicle.*;
import soat_fiap.siaes.interfaces.vehicle.dto.CreateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.UpdateVehicleRequest;
import soat_fiap.siaes.interfaces.vehicle.dto.VehicleResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

@RestController
@RequestMapping("/vehicles")
@Tag(name = "Vehicles")
@SecurityRequirement(name = "bearer-key")
@AllArgsConstructor
public class VehicleController {
    private final CreateVehicleUseCase createVehicleUseCase;
    private final DeleteVehicleUseCase deleteVehicleUseCase;
    private final UpdateVehicleUseCase updateVehicleUseCase;
    private final FindByIdVehicleUseCase findByIdVehicleUseCase;
    private final FindAllVehicleUseCase findAllVehicleUseCase;
    private final FindByPlateVehicleUseCase findByPlateVehicleUseCase;

    @GetMapping
    public ResponseEntity<PageResponse<VehicleResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(findAllVehicleUseCase.execute(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(findByIdVehicleUseCase.execute(id));
    }

    @GetMapping("/plate/{plate}")
    public ResponseEntity<VehicleResponse> findByPlate(@PathVariable String plate) {
        return ResponseEntity.ok(findByPlateVehicleUseCase.execute(plate));
    }

    @PostMapping
    public ResponseEntity<VehicleResponse> save(@RequestBody @Valid CreateVehicleRequest vehicleRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.createVehicleUseCase.execute(vehicleRequest.toDomain()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        deleteVehicleUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleResponse> update(@PathVariable UUID id,
                                                  @RequestBody @Valid UpdateVehicleRequest request) {
        return ResponseEntity.ok(updateVehicleUseCase.execute(id, request));
    }
}