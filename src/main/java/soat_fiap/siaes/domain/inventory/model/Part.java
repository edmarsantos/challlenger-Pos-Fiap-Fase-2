package soat_fiap.siaes.domain.inventory.model;

import soat_fiap.siaes.domain.inventory.enums.ItemType;
import soat_fiap.siaes.domain.inventory.enums.MovementType;
import soat_fiap.siaes.domain.inventory.enums.StockOperation;
import soat_fiap.siaes.domain.inventory.enums.UnitMeasure;
import soat_fiap.siaes.domain.inventory.events.part.StockBelowMinimumEvent;
import soat_fiap.siaes.domain.inventory.events.part.StockMovementEvent;
import soat_fiap.siaes.shared.BusinessException;

import java.math.BigDecimal;
import java.util.UUID;

public class Part extends Item {

    private Integer quantity;
    private Integer reservedQuantity;
    private Integer minimumStockQuantity;
    private String ean;
    private String manufacturer;

    public Part(){}

    public Part(UUID id){
        super(id);
    }

    public Part(String name, BigDecimal unitPrice, UnitMeasure unitMeasure, Integer quantity, Integer reservedQuantity, String ean , String manufacturer, Integer minimumStockQuantity){
        super(name, unitPrice, unitMeasure);

        this.quantity = quantity;
        this.reservedQuantity = reservedQuantity;
        this.ean = ean;
        this.manufacturer = manufacturer;
        this.minimumStockQuantity = minimumStockQuantity;
    }

    public void addStock(int quantityToAdd) {
        validatePositiveQuantity(quantityToAdd);

        this.quantity += quantityToAdd;
        registerEvent(new StockMovementEvent(this, MovementType.ENTRADA, quantityToAdd));

        checkMinimumStockAlert();
    }

    public void removeStock(int quantityToRemove) {
        validatePositiveQuantity(quantityToRemove);
        if (!hasAvailableStock(quantityToRemove)) {
            throw new BusinessException(String.format("Estoque insuficiente para remover. Disponível: %d, Solicitado: %d", this.quantity, quantityToRemove));
        }

        this.quantity -= quantityToRemove;
        registerEvent(new StockMovementEvent(this, MovementType.SAIDA, quantityToRemove));
        checkMinimumStockAlert();
    }

    public void adjustStock(int adjustment) {
        int newStock = this.quantity + adjustment;
        if (newStock < 0) throw new BusinessException("Ajuste resultaria em estoque negativo");

        this.quantity = newStock;
        registerEvent(new StockMovementEvent(this, MovementType.AJUSTE, adjustment));
        checkMinimumStockAlert();
    }

    private void addReserved(int quantityToReserved){
        validatePositiveQuantity(quantityToReserved);
        this.reservedQuantity += quantityToReserved;
    }

    private void removeReserved(int quantityToReserved) {
        validatePositiveQuantity(quantityToReserved);

        if (!hasAvailableReservedStock(quantityToReserved)) {
            throw new BusinessException(String.format("Estoque insuficiente para remover. Disponível: %d, Solicitado: %d", this.reservedQuantity, quantityToReserved));
        }

        this.reservedQuantity -= quantityToReserved;
    }

    public void moveToReserved(int quantity) {
        removeStock(quantity);
        addReserved(quantity);
    }

    public void moveToAvailable(int quantity) {
        removeReserved(quantity);
        addStock(quantity);
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getEan() {
        return ean;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public Integer getMinimumStockQuantity() {
        return minimumStockQuantity;
    }

    public Integer getReservedQuantity() {
        return reservedQuantity;
    }

    public ItemType getType() {
        return ItemType.PART;
    }

    public boolean hasAvailableStock(int requiredQuantity) {
        return this.quantity >= requiredQuantity;
    }

    public boolean hasAvailableReservedStock(int requiredQuantity) {
        return this.reservedQuantity >= requiredQuantity;
    }

    public boolean isBelowMinimumStock() {
        return minimumStockQuantity != null && this.quantity < minimumStockQuantity;
    }

    private void validatePositiveQuantity(int quantity) {
        if (quantity <= 0) {
            throw new BusinessException("Quantidade deve ser maior que zero");
        }
    }

    private void checkMinimumStockAlert() {
        if (!isBelowMinimumStock()) return;
        registerEvent(new StockBelowMinimumEvent(this.getId(), this.getName(), this.quantity, this.minimumStockQuantity));
    }

    public void reserveStock(int quantity) {
        registerEvent(new StockMovementEvent(this, MovementType.SAIDA_OS, quantity));
        moveToReserved(quantity);
    }

    public void cancelReservation(int quantity) {
        registerEvent(new StockMovementEvent(this, MovementType.DEVOLUCAO_OS, quantity));
        moveToAvailable(quantity);
    }

    public void confirmReservation(int quantity) {
        removeReserved(quantity);
    }

    public void setQuantity(Integer quantity) {this.quantity = quantity;}

    public void setReservedQuantity(Integer reservedQuantity) {this.reservedQuantity = reservedQuantity; }

    public void setMinimumStockQuantity(Integer minimumStockQuantity) {this.minimumStockQuantity = minimumStockQuantity;}

    public void setEan(String ean) {this.ean = ean;}

    public void setManufacturer(String manufacturer) {this.manufacturer = manufacturer;}

    public void updatePartData( String name, BigDecimal unitPrice,UnitMeasure unitMeasure,
            Integer quantity, Integer reservedQuantity, Integer minimumStockQuantity,
            String ean, String manufacturer
    ) {

        if (quantity < 0) throw new BusinessException("Quantidade não pode ser negativa");
        if (reservedQuantity < 0) throw new BusinessException("Reservado não pode ser negativo");
        if (minimumStockQuantity < 0) throw new BusinessException("Mínimo não pode ser negativo");

        setName(name);
        setUnitPrice(unitPrice);
        setUnitMeasure(unitMeasure);
        this.quantity = quantity;
        this.reservedQuantity = reservedQuantity;
        this.minimumStockQuantity = minimumStockQuantity;
        this.ean = ean;
        this.manufacturer = manufacturer;
    }

    @Override
    public void handleStockOperation(StockOperation operation, int quantity) {
        switch (operation) {
            case RESERVE_STOCK -> reserveStock(quantity);
            case CONFIRM_RESERVATION -> confirmReservation(quantity);
            case CANCEL_RESERVATION -> cancelReservation(quantity);
            default -> throw new BusinessException("Operação de estoque inválida para a peça: " + operation);
        }
    }

}
