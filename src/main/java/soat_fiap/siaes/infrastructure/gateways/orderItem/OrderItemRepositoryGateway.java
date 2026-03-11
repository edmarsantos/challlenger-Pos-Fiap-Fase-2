package soat_fiap.siaes.infrastructure.gateways.orderItem;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.orderItem.OrderItemGateway;
import soat_fiap.siaes.domain.orderItem.OrderItemDomain;
import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;
import soat_fiap.siaes.infrastructure.persistence.orderItem.repository.OrderItemJpaRepository;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

public class OrderItemRepositoryGateway implements OrderItemGateway {
    private final OrderItemJpaRepository repository;

    public OrderItemRepositoryGateway(OrderItemJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public OrderItemResponse persist(OrderItemDomain orderItem) {
        OrderItemEntity item = OrderItemMapper.toEntity(orderItem);
        OrderItemEntity savedEntity = repository.save(item);
        return OrderItemMapper.toResponse(savedEntity);
    }

    @Override
    public OrderItemResponse findByIdResponse(UUID id) {
        return OrderItemMapper.toResponse(this.findById(id));
    }

    @Override
    public OrderItemDomain findByIdDomain(UUID id) {
        return OrderItemMapper.toDomain(this.findById(id));
    }

    private OrderItemEntity findById(UUID id){
        return repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Item da ordem não encontrado"));
    }

    @Override
    public void deleteById(UUID id) {
        this.repository.deleteById(id);
    }

    @Override
    public List<OrderItemResponse> findAllByOrderActivityId(UUID orderActivityId) {
        return repository.findAllByOrderActivityId(orderActivityId)
                .stream()
                .map(OrderItemMapper::toResponse)
                .toList();
    }

    @Override
    public PageResponse<OrderItemResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderItemEntity> entityPage = repository.findAll(pageable);

        List<OrderItemResponse> responses = entityPage.getContent()
                .stream()
                .map(OrderItemMapper::toResponse)
                .toList();

        return new PageResponse<>(
                responses,
                entityPage.getNumber(),
                entityPage.getSize(),
                entityPage.getTotalElements(),
                entityPage.getTotalPages()
        );
    }
}
