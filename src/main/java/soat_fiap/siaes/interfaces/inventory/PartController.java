package soat_fiap.siaes.interfaces.inventory;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.inventory.part.*;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.interfaces.inventory.dto.part.*;
import soat_fiap.siaes.interfaces.inventory.dto.stockmovement.ProcessStockOperationRequest;
import soat_fiap.siaes.interfaces.inventory.dto.stockmovement.StockMovementResponse;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/parts")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Parts")
public class PartController {

    private final CreatePartUseCase createUseCase;
    private final UpdatePartUseCase updateUseCase;
    private final GetPartByIdUseCase getByIdUseCase;
    private final ListPartsUseCase listUseCase;
    private final DeletePartUseCase deleteUseCase;

    private final AddStockUseCase addStockUseCase;
    private final AdjustStockUseCase adjustStockUseCase;
    private final ProcessStockOperationUseCase processStockOperationUseCase;
    private final ListBelowMinimumStockUseCase listBelowMinUseCase;



    public PartController(
            CreatePartUseCase createUseCase,
            UpdatePartUseCase updateUseCase,
            GetPartByIdUseCase getByIdUseCase,
            ListPartsUseCase listUseCase,
            DeletePartUseCase deleteUseCase,
            AddStockUseCase addStockUseCase,
            AdjustStockUseCase adjustStockUseCase,
            ProcessStockOperationUseCase processStockOperationUseCase,
            ListBelowMinimumStockUseCase listBelowMinUseCase
    ) {
        this.createUseCase = createUseCase;
        this.updateUseCase = updateUseCase;
        this.getByIdUseCase = getByIdUseCase;
        this.listUseCase = listUseCase;
        this.deleteUseCase = deleteUseCase;
        this.addStockUseCase = addStockUseCase;
        this.adjustStockUseCase = adjustStockUseCase;
        this.processStockOperationUseCase = processStockOperationUseCase;
        this.listBelowMinUseCase = listBelowMinUseCase;
    }

    @PostMapping
    public ResponseEntity<PartResponse> save(@RequestBody @Valid CreatePartRequest request) {
        var created = createUseCase.execute(request.toModel());
        return ResponseEntity.status(HttpStatus.CREATED).body(new PartResponse(created));
    }

    @GetMapping
    public ResponseEntity<PageResponse<PartResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {
        PaginationRequest pagination = new PaginationRequest(page, size, sortBy, direction);

        var result = listUseCase.execute(pagination);

        return ResponseEntity.ok(
                new PageResponse<>(
                        result.content().stream().map(PartResponse::new).toList(),
                        result.number(),
                        result.size(),
                        result.totalElements(),
                        result.totalPages()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartResponse> findById(@PathVariable UUID id) {
        var part = getByIdUseCase.execute(id);
        return ResponseEntity.ok(new PartResponse(part));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartResponse> update(
            @PathVariable UUID id,
            @RequestBody @Valid UpdatePartRequest request
    ) {
        var part = updateUseCase.execute(id, request.toModel());
        return ResponseEntity.ok(new PartResponse(part));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/stock/add")
    public ResponseEntity<PartResponse> addStock(
            @PathVariable UUID id,
            @RequestBody @Valid AddStockRequest request
    ) {
        var part = addStockUseCase.execute(id, request.quantity());
        return ResponseEntity.ok(new PartResponse(part));
    }

    @PatchMapping("/{id}/stock/adjust")
    public ResponseEntity<PartResponse> adjustStock(
            @PathVariable UUID id,
            @RequestBody @Valid AdjustStockRequest request
    ) {
        var part = adjustStockUseCase.execute(id, request.adjustment());
        return ResponseEntity.ok(new PartResponse(part));
    }

    @GetMapping("/stock/below-minimum")
    public ResponseEntity<List<PartResponse>> findAllBelowMinimumStock() {
        var parts = listBelowMinUseCase.execute()
                .stream()
                .map(PartResponse::new)
                .toList();

        return ResponseEntity.ok(parts);
    }

    @PatchMapping("/{id}/stock/operation")
    public ResponseEntity<StockMovementResponse> processStockOperation(
            @PathVariable UUID id,
            @RequestBody @Valid ProcessStockOperationRequest request
    ) {
        MovementType movementType = toMovementType(request.operation());

        StockMovement movement = processStockOperationUseCase.execute(
                id,
                movementType,
                request.quantity()
        );

        return ResponseEntity.ok(StockMovementResponse.fromDomain(movement));
    }

    private MovementType toMovementType(StockOperation operation) {
        return switch (operation) {
            case RESERVE_STOCK -> MovementType.SAIDA_OS;
            case CANCEL_RESERVATION -> MovementType.DEVOLUCAO_OS;
            case CONFIRM_RESERVATION -> MovementType.AJUSTE;
        };
    }

}
