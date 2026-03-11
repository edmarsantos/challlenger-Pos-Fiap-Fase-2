package soat_fiap.siaes.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import soat_fiap.siaes.application.gateways.inventory.item.ItemGateway;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.application.gateways.inventory.shared.DomainEventPublisher;
import soat_fiap.siaes.application.gateways.inventory.stockmovement.StockMovementGateway;
import soat_fiap.siaes.application.gateways.inventory.supply.SupplyGateway;
import soat_fiap.siaes.application.useCase.inventory.item.GetItemByIdUseCase;
import soat_fiap.siaes.application.useCase.inventory.part.*;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.ListStockMovementsByPartUseCase;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.ListStockMovementsUseCase;
import soat_fiap.siaes.application.useCase.inventory.stockmovement.RegisterStockMovementUseCase;
import soat_fiap.siaes.application.useCase.inventory.supply.*;

@Configuration
public class InventoryConfig {
    @Bean
    public AddStockUseCase addStockUseCase(
            PartGateway partGateway,
            DomainEventPublisher domainEventPublisher
    ) {
        return new AddStockUseCase(partGateway, domainEventPublisher);
    }

    @Bean
    public AdjustStockUseCase adjustStockUseCase(
            PartGateway partGateway,
            DomainEventPublisher domainEventPublisher
    ) {
        return new AdjustStockUseCase(partGateway, domainEventPublisher);
    }

    @Bean
    public CreatePartUseCase createPartUseCase(PartGateway partGateway) {
        return new CreatePartUseCase(partGateway);
    }

    @Bean
    public DeletePartUseCase deletePartUseCase(PartGateway partGateway) {
        return new DeletePartUseCase(partGateway);
    }

       @Bean
   public GetPartByIdUseCase getPartByIdUseCase(PartGateway partGateway) {
        return new GetPartByIdUseCase(partGateway);
    }

        @Bean
    public ListBelowMinimumStockUseCase listBelowMinimumStockUseCase(PartGateway partGateway) {
        return new ListBelowMinimumStockUseCase(partGateway);
    }

    @Bean
    public ListPartsUseCase listPartsUseCase(PartGateway partGateway) {
        return new ListPartsUseCase(partGateway);
    }


    @Bean
    public ProcessStockOperationUseCase processStockOperationUseCase(
            PartGateway partGateway,
            StockMovementGateway stockMovementGateway
    ) {
        return new ProcessStockOperationUseCase(partGateway,stockMovementGateway);
    }

    @Bean
    public UpdatePartUseCase updatePartUseCase(PartGateway partGateway) {
        return new UpdatePartUseCase(partGateway);
    }

    @Bean
    public CreateSupplyUseCase createSupplyUseCase(SupplyGateway supplyGateway) {
        return new CreateSupplyUseCase(supplyGateway);
    }

    @Bean
    public DeleteSupplyUseCase deleteSupplyUseCase(SupplyGateway supplyGateway) {
        return new DeleteSupplyUseCase(supplyGateway);
    }

    @Bean
    public GetSupplyByIdUseCase getSupplyByIdUseCase(SupplyGateway supplyGateway) {
        return new GetSupplyByIdUseCase(supplyGateway);
    }

    @Bean
    public ListSupplyUseCase listSupplyUseCase(SupplyGateway supplyGateway) {
        return new ListSupplyUseCase(supplyGateway);
    }

    @Bean
    public UpdateSupplyAvailableUseCase updateSupplyAvailableUseCase(SupplyGateway supplyGateway) {
        return new UpdateSupplyAvailableUseCase(supplyGateway);
    }

    @Bean
    public UpdateSupplyUseCase updateSupplyUseCase(SupplyGateway supplyGateway) {
        return new UpdateSupplyUseCase(supplyGateway);
    }

    @Bean
    public ListStockMovementsByPartUseCase listStockMovementsByPartUseCase(StockMovementGateway stockMovementGateway) {
        return new ListStockMovementsByPartUseCase(stockMovementGateway);
    }

    @Bean
    public ListStockMovementsUseCase listStockMovementsUseCase(StockMovementGateway stockMovementGateway) {
        return new ListStockMovementsUseCase(stockMovementGateway);
    }

    @Bean
    public RegisterStockMovementUseCase registerStockMovementUseCase(
            StockMovementGateway stockMovementGateway,
            PartGateway partGateway
    ) {
        return new RegisterStockMovementUseCase(stockMovementGateway, partGateway);
    }

    @Bean
    public GetItemByIdUseCase getItemByIdUseCase(ItemGateway itemGateway) {
        return new GetItemByIdUseCase(itemGateway);
    }
}
