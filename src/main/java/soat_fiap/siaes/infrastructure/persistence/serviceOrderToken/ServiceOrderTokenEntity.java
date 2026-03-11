package soat_fiap.siaes.infrastructure.persistence.serviceOrderToken;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_service_order_token")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceOrderTokenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(name = "service_order_id", nullable = false)
    private UUID serviceOrderId;

    @Column(nullable = false)
    private LocalDateTime expiration;
}
