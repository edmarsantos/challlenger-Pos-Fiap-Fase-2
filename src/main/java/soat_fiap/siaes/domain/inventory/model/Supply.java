package soat_fiap.siaes.domain.inventory.model;

import soat_fiap.siaes.domain.inventory.enums.ItemType;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.shared.BusinessException;

import java.math.BigDecimal;

public class Supply extends Item {

    private String supplier;
    private Boolean available;

    public Supply(){}

    public Supply(String name, BigDecimal unitPrice, UnitMeasure unitMeasure, String supplier, Boolean available) {
        super(name, unitPrice, unitMeasure);
        this.supplier = supplier;
        this.available = available;
    }

    public String getSupplier() {
        return supplier;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailability(Boolean available) {
        if (available == null) {
            throw new IllegalArgumentException("Disponibilidade deve ser informada");
        }
        this.available = available;
    }

    public void setSupplier(String supplier) {this.supplier = supplier; }

    public void setName(String name) { super.name = name;}

    public void setUnitPrice(BigDecimal unitPrice) {
        super.unitPrice = unitPrice;
    }

    public void setUnitMeasure(UnitMeasure unitMeasure) {
        super.unitMeasure = unitMeasure;
    }

    public void handleStockOperation(StockOperation operation, int quantity) {
        if (Boolean.FALSE.equals(available))
            throw new BusinessException("Não há insumo disponível em estoque para o item: " + name);
    }

    public ItemType getType() {
        return ItemType.SUPPLY;
    }


}


