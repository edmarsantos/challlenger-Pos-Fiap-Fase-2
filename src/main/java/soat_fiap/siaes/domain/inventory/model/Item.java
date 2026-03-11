package soat_fiap.siaes.domain.inventory.model;

import soat_fiap.siaes.domain.inventory.enums.ItemType;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;

import java.math.BigDecimal;
import java.util.UUID;

public abstract class Item extends AggregateRoot {

    private UUID id;

    protected String name;
    protected BigDecimal unitPrice;
    protected UnitMeasure unitMeasure;

    public Item(){}

    public Item(UUID id) {
        this.id = id;
    }

    public Item(String name, BigDecimal unitPrice, UnitMeasure unitMeasure) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.unitMeasure = unitMeasure;
    }

    public UUID getId() {
        return id;
    }

    protected void setId(UUID id) {this.id = id; }

    public String getIdAsString() {
        return id.toString();
    }

    public String getName() {
        return name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public UnitMeasure getUnitMeasure() {
        return unitMeasure;
    }

    protected void setName(String name) {
        this.name = name;
    }

    protected void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    protected void setUnitMeasure(UnitMeasure unitMeasure) {
        this.unitMeasure = unitMeasure;
    }

    public abstract ItemType getType();

    public abstract void handleStockOperation(StockOperation operation, int quantity);


}
