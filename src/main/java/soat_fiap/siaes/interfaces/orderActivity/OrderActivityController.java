package soat_fiap.siaes.interfaces.orderActivity;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.orderActivity.*;
import soat_fiap.siaes.interfaces.orderActivity.dto.AddOrderActivityRequest;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/order-activities")
@SecurityRequirement(name = "bearer-key")
@RequiredArgsConstructor
@Tag(name = "Order Activity")
public class OrderActivityController {
    private final FindByIdOrderActivityUseCase findByIdOrderActivityUseCase;
    private final DeleteOrderActivityUseCase deleteOrderActivityUseCase;
    private final FindByServiceOrderIdUseCase findByServiceOrder;
    private final CreateOrderActivityUseCase createOrderActivityUseCase;
    private final UpdateOrderActivityUseCase updateOrderActivityUseCase;

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderActivityResponse>> getByOrder(@PathVariable UUID orderId) {
        return ResponseEntity.ok(findByServiceOrder.execute(orderId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderActivityResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(findByIdOrderActivityUseCase.execute(id));
    }

    @PostMapping
    public ResponseEntity<OrderActivityResponse> create(@RequestBody @Valid AddOrderActivityRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createOrderActivityUseCase.execute(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderActivityResponse> update(@PathVariable UUID id, @RequestBody @Valid AddOrderActivityRequest request) {
        return ResponseEntity.ok(updateOrderActivityUseCase.execute(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteOrderActivityUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
