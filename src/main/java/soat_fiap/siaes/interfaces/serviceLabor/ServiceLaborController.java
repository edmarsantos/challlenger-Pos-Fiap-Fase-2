package soat_fiap.siaes.interfaces.serviceLabor;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.serviceLabor.*;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborRequest;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

@RestController
@RequestMapping("/service-labor")
@SecurityRequirement(name = "bearer-key")
@RequiredArgsConstructor
@Tag(name = "Service Labor")
public class ServiceLaborController {
    private final CreateServiceLaborUseCase createServiceLaborUseCase;
    private final DeleteServiceLaborUseCase deleteServiceLaborUseCase;
    private final UpdateServiceLaborUseCase updateServiceLaborUseCase;
    private final FindByIdServiceLaborUseCase findByIdServiceLaborUseCase;
    private final FindAllServiceLaborUseCase findAllServiceLaborUseCase;

    @GetMapping
    public ResponseEntity<PageResponse<ServiceLaborResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(findAllServiceLaborUseCase.execute(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceLaborResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(findByIdServiceLaborUseCase.execute(id));
    }

    @PostMapping
    public ResponseEntity<ServiceLaborResponse> create(@RequestBody @Valid ServiceLaborRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createServiceLaborUseCase.execute(request.toDomain()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceLaborResponse> update(@PathVariable UUID id, @RequestBody @Valid ServiceLaborRequest request) {
        return ResponseEntity.ok(updateServiceLaborUseCase.execute(request.toDomain(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        deleteServiceLaborUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
