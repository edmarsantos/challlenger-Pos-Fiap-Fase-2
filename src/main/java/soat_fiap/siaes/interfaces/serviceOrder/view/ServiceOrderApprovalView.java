package soat_fiap.siaes.interfaces.serviceOrder.view;

import java.math.BigDecimal;
import java.util.List;

public record ServiceOrderApprovalView(
        UserView user,
        VehicleView vehicle,
        String orderStatusEnum,
        List<ItemView> items,
        BigDecimal grandTotal
) {
    public record UserView(String name, String email) {}
    public record VehicleView(String plate) {}

    public record ItemView(ServiceLaborView serviceLabor, List<SupplyView> supplies) {}

    public record ServiceLaborView(String description, BigDecimal laborCost) {}

    public record SupplyView(PartStockView partStock, Integer quantity, BigDecimal unitPrice) {}

    public record PartStockView(String name) {}
}

