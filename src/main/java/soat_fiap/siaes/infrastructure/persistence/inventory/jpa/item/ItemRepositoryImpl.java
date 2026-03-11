package soat_fiap.siaes.infrastructure.persistence.inventory.jpa.item;

import org.springframework.stereotype.Repository;
import soat_fiap.siaes.application.gateways.inventory.item.ItemGateway;
import soat_fiap.siaes.domain.inventory.model.Item;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.domain.inventory.model.Supply;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.ItemEntity;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.PartEntity;
import soat_fiap.siaes.infrastructure.persistence.inventory.entities.SupplyEntity;
import soat_fiap.siaes.infrastructure.persistence.inventory.mappers.PartMapper;
import soat_fiap.siaes.infrastructure.persistence.inventory.mappers.SupplyMapper;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ItemRepositoryImpl implements ItemGateway {

    private final ItemJpaRepository jpaRepository;

    public ItemRepositoryImpl(ItemJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Item> findById(UUID id) {
        return jpaRepository.findById(id).map(this::toDomainPolymorphic);
    }

    @Override
    public Item save(Item item) {
        ItemEntity saved = jpaRepository.save(toEntityPolymorphic(item));
        return toDomainPolymorphic(saved);
    }

    @Override
    public List<Item> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(this::toDomainPolymorphic)
                .toList();
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }


    private Item toDomainPolymorphic(ItemEntity entity) {
        if (entity instanceof PartEntity pe) {
            return PartMapper.toDomain(pe);
        }
        if (entity instanceof SupplyEntity se) {
            return SupplyMapper.toDomain(se);
        }
        throw new IllegalArgumentException("Tipo de ItemEntity desconhecido: " + entity.getClass());
    }

    private ItemEntity toEntityPolymorphic(Item item) {
        return switch (item.getType()) {
            case PART -> PartMapper.toEntity((Part) item);
            case SUPPLY -> SupplyMapper.toEntity((Supply) item);
        };
    }
}
