package soat_fiap.siaes.interfaces.inventory;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.ListStockMovementsByPartUseCase;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.ListStockMovementsUseCase;
import soat_fiap.siaes.domain.inventory.model.StockMovement;
import soat_fiap.siaes.interfaces.inventory.dto.stockmovement.StockMovementResponse;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.UUID;

@RestController
@RequestMapping("/stock-movements")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Stock Movements")
public class StockMovementController {

    private final ListStockMovementsUseCase listAllUseCase;
    private final ListStockMovementsByPartUseCase listByPartUseCase;

    public StockMovementController(
            ListStockMovementsUseCase listAllUseCase,
            ListStockMovementsByPartUseCase listByPartUseCase
    ) {
        this.listAllUseCase = listAllUseCase;
        this.listByPartUseCase = listByPartUseCase;
    }

    @GetMapping
    public ResponseEntity<PageResponse<StockMovementResponse>> findAll(@ParameterObject Pageable pageable) {
        PaginationRequest req = pageableToRequest(pageable, "createdAt", "DESC");

        PageResponse<StockMovement> result = listAllUseCase.execute(req);

        PageResponse<StockMovementResponse> response =
                new PageResponse<>(
                        result.content().stream().map(StockMovementResponse::fromDomain).toList(),
                        result.number(),
                        result.size(),
                        result.totalElements(),
                        result.totalPages()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/part/{partId}")
    public ResponseEntity<PageResponse<StockMovementResponse>> findByPart(
            @PathVariable UUID partId,
            @ParameterObject Pageable pageable
    ) {
        PaginationRequest req = pageableToRequest(pageable, "createdAt", "DESC");

        PageResponse<StockMovement> result = listByPartUseCase.execute(partId, req);

        PageResponse<StockMovementResponse> response =
                new PageResponse<>(
                        result.content().stream().map(StockMovementResponse::fromDomain).toList(),
                        result.number(),
                        result.size(),
                        result.totalElements(),
                        result.totalPages()
                );

        return ResponseEntity.ok(response);
    }

    private PaginationRequest pageableToRequest(Pageable pageable, String defaultSort, String defaultDir) {
        return new PaginationRequest(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSort().isSorted()
                        ? pageable.getSort().iterator().next().getProperty()
                        : defaultSort,
                pageable.getSort().isSorted()
                        ? pageable.getSort().iterator().next().getDirection().name()
                        : defaultDir
        );
    }
}
