package soat_fiap.siaes.interfaces.inventory;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.inventory.supply.*;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.interfaces.inventory.dto.supply.CreateSupplyRequest;
import soat_fiap.siaes.interfaces.inventory.dto.supply.SupplyResponse;
import soat_fiap.siaes.interfaces.inventory.dto.supply.UpdateSupplyAvailableRequest;
import soat_fiap.siaes.interfaces.inventory.dto.supply.UpdateSupplyRequest;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.UUID;

@RestController
@SecurityRequirement(name = "bearer-key")
@RequestMapping("/supply")
@Tag(name = "Supplies")
public class SupplyController {

    private final CreateSupplyUseCase createSupplyUseCase;
    private final ListSupplyUseCase listSupplyUseCase;
    private final GetSupplyByIdUseCase getSupplyByIdUseCase;
    private final UpdateSupplyUseCase updateSupplyUseCase;
    private final DeleteSupplyUseCase deleteSupplyUseCase;
    private final UpdateSupplyAvailableUseCase updateSupplyAvailabilityUseCase;

    public SupplyController(CreateSupplyUseCase createSupplyUseCase,
                            ListSupplyUseCase listSupplyUseCase,
                            GetSupplyByIdUseCase getSupplyByIdUseCase,
                            UpdateSupplyUseCase updateSupplyUseCase,
                            DeleteSupplyUseCase deleteSupplyUseCase,
                            UpdateSupplyAvailableUseCase updateSupplyAvailabilityUseCase) {

        this.createSupplyUseCase = createSupplyUseCase;
        this.listSupplyUseCase = listSupplyUseCase;
        this.getSupplyByIdUseCase = getSupplyByIdUseCase;
        this.updateSupplyUseCase = updateSupplyUseCase;
        this.deleteSupplyUseCase = deleteSupplyUseCase;
        this.updateSupplyAvailabilityUseCase = updateSupplyAvailabilityUseCase;
    }

        @PostMapping
        public ResponseEntity<SupplyResponse> save(@RequestBody @Valid CreateSupplyRequest request) {
            Supply createdSupply = createSupplyUseCase.execute(
                    request.name(),
                    request.unitPrice(),
                    request.unitMeasure(),
                    request.supplier(),
                    request.available()
            );
            return ResponseEntity.ok(new SupplyResponse(createdSupply));
        }

    @GetMapping
    public ResponseEntity<PageResponse<SupplyResponse>> findAll(@ParameterObject Pageable pageable) {
        PaginationRequest request = new PaginationRequest(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSort().isSorted()
                        ? pageable.getSort().iterator().next().getProperty()
                        : "name",
                pageable.getSort().isSorted()
                        ? pageable.getSort().iterator().next().getDirection().name()
                        : "ASC"
        );

        PageResponse<Supply> result = listSupplyUseCase.execute(request);

        PageResponse<SupplyResponse> response = new PageResponse<>(
                result.content().stream().map(SupplyResponse::new).toList(),
                result.number(),
                result.size(),
                result.totalElements(),
                result.totalPages()
        );

        return ResponseEntity.ok(response);
    }

        @GetMapping("/{id}")
        public ResponseEntity<SupplyResponse> findById(@PathVariable UUID id) {
            Supply supply = getSupplyByIdUseCase.execute(id);
            return ResponseEntity.ok(new SupplyResponse(supply));
        }

        @PutMapping("/{id}")
        public ResponseEntity<SupplyResponse> update(@PathVariable UUID id,
                @RequestBody @Valid UpdateSupplyRequest request) {
            Supply updatedSupply = updateSupplyUseCase.execute(id, request.toCommand());
            return ResponseEntity.ok(new SupplyResponse(updatedSupply));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable UUID id) {
            deleteSupplyUseCase.execute(id);
            return ResponseEntity.noContent().build();
        }

        @PatchMapping("/{id}/availability")
        public ResponseEntity<SupplyResponse> updateAvailability(
                @PathVariable UUID id,
                @RequestBody @Valid UpdateSupplyAvailableRequest request) {

            Supply updatedSupply = updateSupplyAvailabilityUseCase.execute(id, request.available());
            return ResponseEntity.ok(new SupplyResponse(updatedSupply));
        }

    }

