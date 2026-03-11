package soat_fiap.siaes.infrastructure.persistence.inventory.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "items")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type")
public abstract class ItemEntity {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid")
    private UUID id;

    private String name;
    private BigDecimal unitPrice;

    @Enumerated(EnumType.STRING)
    private UnitMeasure unitMeasure;
}
