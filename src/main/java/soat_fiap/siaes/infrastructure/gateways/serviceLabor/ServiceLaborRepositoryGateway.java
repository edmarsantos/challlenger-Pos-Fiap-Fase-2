package soat_fiap.siaes.infrastructure.gateways.serviceLabor;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import soat_fiap.siaes.application.gateways.serviceLabor.ServiceLaborGateway;
import soat_fiap.siaes.domain.serviceLabor.ServiceLaborDomain;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.entity.ServiceLaborEntity;
import soat_fiap.siaes.infrastructure.persistence.serviceLabor.repository.ServiceLaborJpaRepository;
import soat_fiap.siaes.interfaces.serviceLabor.dto.ServiceLaborResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

public class ServiceLaborRepositoryGateway implements ServiceLaborGateway {
    private final ServiceLaborJpaRepository repository;

    public ServiceLaborRepositoryGateway(ServiceLaborJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean existsByDescription(String description) {
        return this.repository.existsByDescription(description);
    }

    @Override
    public ServiceLaborResponse persist(ServiceLaborDomain domain) {
        ServiceLaborEntity item = ServiceLaborMapper.toEntity(domain);
        ServiceLaborEntity savedEntity = repository.save(item);
        return ServiceLaborMapper.toResponse(savedEntity);
    }

    @Override
    public boolean existsById(UUID id) {
        return this.repository.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {
        this.repository.deleteById(id);
    }

    @Override
    public boolean existsByDescriptionAndIdNot(String description, UUID id) {
        return this.repository.existsByDescriptionAndIdNot(description, id);
    }

    @Override
    public ServiceLaborResponse findByIdResponse(UUID id) {
        return ServiceLaborMapper.toResponse(this.findById(id));
    }

    @Override
    public PageResponse<ServiceLaborResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ServiceLaborEntity> entityPage = repository.findAll(pageable);

        List<ServiceLaborResponse> responses = entityPage.getContent()
                .stream()
                .map(ServiceLaborMapper::toResponse)
                .toList();

        return new PageResponse<>(
                responses,
                entityPage.getNumber(),
                entityPage.getSize(),
                entityPage.getTotalElements(),
                entityPage.getTotalPages()
        );
    }

    private ServiceLaborEntity findById(UUID id) {
        return this.repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("serviço não encontrado"));
    }
}
