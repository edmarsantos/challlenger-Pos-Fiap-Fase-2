package soat_fiap.siaes.infrastructure.gateways.serviceOrder;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.serviceOrder.ServiceOrderGateway;
import soat_fiap.siaes.application.useCase.helper.HelperUseCase;
import soat_fiap.siaes.application.useCase.serviceOrder.ServiceOrderStockItemDTO;
import soat_fiap.siaes.domain.serviceOrder.ServiceOrderDomain;
import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.entity.ServiceOrderEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceOrder.repository.ServiceOrderJpaRepository;
import soat_fiap.siaes.domain.user.document.DocumentFactory;
import soat_fiap.siaes.interfaces.serviceOrder.dto.ServiceOrderResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

public class ServiceOrderRepositoryGateway implements ServiceOrderGateway {
    @PersistenceContext
    private EntityManager entityManager;

    private final ServiceOrderJpaRepository repository;
    private final HelperUseCase helperUseCase;

    public ServiceOrderRepositoryGateway(ServiceOrderJpaRepository repository, HelperUseCase helperUseCase) {
        this.repository = repository;
        this.helperUseCase = helperUseCase;
    }

    @Override
    public PageResponse<ServiceOrderResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mapperToResponse(repository.findAll(pageable));
    }
    @Override
    public ServiceOrderEntity findEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Service Order não encontrada: " + id));
    }

    @Override
    public ServiceOrderResponse findByIdResponse(UUID id) {
        return ServiceOrderMapper.toResponse(this.findById(id));
    }

    @Override
    public PageResponse<ServiceOrderResponse> findByUserDocumentValue(String cpfCnpj, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mapperToResponse(repository.findByUserDocumentValue(DocumentFactory.fromString(cpfCnpj), pageable));
    }

    @Override
    public PageResponse<ServiceOrderResponse> findByUserId(UUID userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mapperToResponse(repository.findByUserId(userId, pageable));
    }

    @Override
    public PageResponse<ServiceOrderResponse> findByVehicleId(UUID vehicleId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mapperToResponse(repository.findByVehicleId(vehicleId, pageable));
    }

    @Override
    public PageResponse<ServiceOrderResponse> findByVehiclePlateIgnoreCase(String plate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mapperToResponse(repository.findByVehiclePlateIgnoreCase(plate, pageable));
    }

    @Override
    public PageResponse<ServiceOrderResponse> findAllMe(int page, int size) {
        return this.findByUserId(
                helperUseCase.carregarUsuarioEximioJWT().getId(),
                page,
                size
        );
    }


    @Override
    public ServiceOrderEntity findByIdEntity(UUID id) {
        return this.findById(id);
    }

    @Override
    @Transactional
    public ServiceOrderDomain persist(ServiceOrderDomain serviceOrderDomain) {
        return ServiceOrderMapper.toDomain(
                repository.save(
                        ServiceOrderMapper
                                .toEntity(
                                        serviceOrderDomain
                                )
                )
        );
    }

    @Override
    @Transactional
    public void updateStatus(ServiceOrderDomain domain) {
        repository.updateStatus(
                domain.getId(),
                domain.getStatus(),
                domain.getEndTime()
        );
    }

    @Override
    public boolean existsById(UUID uuid) {
        return this.repository.existsById(uuid);
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        this.repository.deleteById(id);
    }

    @Override
    public ServiceOrderDomain findByIdDomain(UUID id) {
        return ServiceOrderMapper.toDomain(this.findById(id));
    }

    @Transactional
    @Override
    public List<ServiceOrderStockItemDTO> loadStockItems(UUID serviceOrderId) {

        var entity = this.findById(serviceOrderId);

        if (entity.getOrderActivities() == null) {
            return List.of();
        }

        return entity.getOrderActivities().stream()
                .filter(a -> a.getOrderItems() != null)
                .flatMap(a -> a.getOrderItems().stream())
                .filter(oi -> oi.getPartStock() != null && oi.getQuantity() != null)
                .map(oi -> new ServiceOrderStockItemDTO(
                        oi.getPartStock().getId(),
                        oi.getQuantity()
                ))
                .toList();
    }

    @Override
    @Transactional
    public ServiceOrderResponse findByIdResponseForce(UUID id) {
        entityManager.flush();
        entityManager.clear();
        return ServiceOrderMapper.toResponse(this.findById(id));
    }


    public ServiceOrderEntity findById(UUID id) {
        return this.repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Ordem de serviço não encontrado"));
    }

    private PageResponse<ServiceOrderResponse> mapperToResponse(Page<ServiceOrderEntity> entityPage){
        List<ServiceOrderResponse> responses = entityPage.getContent()
                .stream()
                .map(ServiceOrderMapper::toResponse)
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
