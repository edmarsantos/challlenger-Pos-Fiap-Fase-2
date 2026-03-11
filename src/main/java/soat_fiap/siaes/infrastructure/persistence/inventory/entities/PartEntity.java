package soat_fiap.siaes.infrastructure.persistence.inventory.entities;

import jakarta.persistence.*;
import lombok.*;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;

import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@DiscriminatorValue("part")
public class PartEntity extends ItemEntity {

    private Integer quantity;
    private Integer reservedQuantity;
    private Integer minimumStockQuantity;
    private String ean;
    private String manufacturer;

    public static PartEntity reference(UUID id) {
        PartEntity entity = new PartEntity();
        entity.setId(id);
        return entity;
    }
}
