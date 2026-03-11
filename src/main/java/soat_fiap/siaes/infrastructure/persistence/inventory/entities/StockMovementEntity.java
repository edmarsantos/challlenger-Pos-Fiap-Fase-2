package soat_fiap.siaes.infrastructure.persistence.inventory.entities;

import jakarta.persistence.*;
import lombok.*;
import soat_fiap.siaes.domain.inventory.enums.MovementType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "stock_movements")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Integer balanceAfter;

    @Column(nullable = false)
    private Integer balanceBefore;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private MovementType type;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "part_id", nullable = false)
    private UUID partId;

    @Column(name = "order_id")
    private UUID orderId;
}
