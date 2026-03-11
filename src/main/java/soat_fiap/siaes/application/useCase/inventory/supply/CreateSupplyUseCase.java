package soat_fiap.siaes.application.useCase.inventory.supply;

import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.model.Supply;

import java.math.BigDecimal;

public class CreateSupplyUseCase {

    private final SupplyGateway supplyGateway;

    public CreateSupplyUseCase(SupplyGateway supplyGateway) {
        this.supplyGateway = supplyGateway;
    }

    public Supply execute(String name, BigDecimal unitPrice, UnitMeasure unitMeasure, String supplier, Boolean available) {
        Supply supply = new Supply(name, unitPrice, unitMeasure, supplier, available);

        return supplyGateway.save(supply);
    }

}
