package soat_fiap.siaes.infrastructure.gateways.orderActivity;

import soat_fiap.siaes.application.gateways.orderActivity.OrderActivityGateway;
import soat_fiap.siaes.domain.orderActivity.OrderActivityDomain;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.entity.OrderActivityEntity;
import soat_fiap.siaes.infrastructure.persistence.orderActivity.repository.OrderActivityJpaRepository;
import soat_fiap.siaes.interfaces.orderActivity.dto.OrderActivityResponse;

import java.util.List;
import java.util.UUID;

public class OrderActivityRepositoryGateway implements OrderActivityGateway {
    private final OrderActivityJpaRepository repository;

    public OrderActivityRepositoryGateway(OrderActivityJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public OrderActivityResponse findByIdResponse(UUID id) {
        return OrderActivityMapper.toResponse(this.findById(id));
    }

    @Override
    public void deleteById(UUID id) {
        this.repository.deleteById(id);
    }

    @Override
    public List<OrderActivityResponse> findByServiceOrder(UUID orderId) {
        return this.repository.findByServiceOrderId(orderId)
                .stream()
                .map(OrderActivityMapper::toResponse)
                .toList();
    }

    @Override
    public OrderActivityDomain persist(OrderActivityDomain activity) {
        return OrderActivityMapper
                .toDomain(
                        repository.save(
                                OrderActivityMapper
                                        .toEntity(
                                                activity
                                        )
                        )
                );
    }

    @Override
    public boolean existsById(UUID id) {
        return repository.existsById(id);
    }

    @Override
    public OrderActivityDomain findByIdDomain(UUID id) {
        return OrderActivityMapper.toDomain(this.findById(id));
    }

    private OrderActivityEntity findById(UUID id){
       return repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Item activity não encontrado"));
    }
}
