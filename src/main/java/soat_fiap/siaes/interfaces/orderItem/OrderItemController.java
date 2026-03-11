package soat_fiap.siaes.interfaces.orderItem;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.orderItem.*;
import soat_fiap.siaes.interfaces.orderItem.dto.AddOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.CreateOrderItemRequest;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/order-items")
@SecurityRequirement(name = "bearer-key")
@RequiredArgsConstructor
@Tag(name = "Order Item")
public class OrderItemController {
    private final CreateOrderItemUseCase createOrderItemInteractor;
    private final UpdateOrderItemUseCase updateOrderItemInteractor;
    private final FindByIdOrderItemUseCase findByIdOrderItemInteractor;
    private final DeleteOrderItemUseCase deleteOrderItemInteractor;
    private final FindAllByOrderUseCase findAllByOrderActivity;
    private final FindAllOrderItemlUseCase findAllInteractor;

    @GetMapping
    public ResponseEntity<PageResponse<OrderItemResponse>> listOrderItem(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(findAllInteractor.execute(page, size));
    }

    @GetMapping("/item/{itemId}")
    public ResponseEntity<List<OrderItemResponse>> getByOrderActivity(@PathVariable UUID itemId) {
        return ResponseEntity.ok(findAllByOrderActivity.execute(itemId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponse> getById(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(findByIdOrderItemInteractor.execute(id));
    }

    @PostMapping
    public ResponseEntity<OrderItemResponse> create(@RequestBody AddOrderItemRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createOrderItemInteractor.execute(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItemResponse> update(@PathVariable UUID id, @RequestBody CreateOrderItemRequest request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updateOrderItemInteractor.execute(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteOrderItemInteractor.execute(id);
        return ResponseEntity.noContent().build();
    }
}
