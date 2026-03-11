package soat_fiap.siaes.infrastructure.persistence.inventory.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@DiscriminatorValue("supply")
public class SupplyEntity extends ItemEntity {

    private Boolean available;
    private String supplier;
}
