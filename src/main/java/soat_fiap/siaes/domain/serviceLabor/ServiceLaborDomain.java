package soat_fiap.siaes.domain.serviceLabor;

import java.math.BigDecimal;
import java.util.UUID;

public class ServiceLaborDomain {
    private UUID id;
    private String description;
    private BigDecimal laborCost;

    public ServiceLaborDomain(UUID id, String description, BigDecimal laborCost) {
        this.id = id;
        this.description = description;
        this.laborCost = laborCost;
    }

    public ServiceLaborDomain() {
    }

    public UUID getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getLaborCost() {
        return laborCost;
    }
}