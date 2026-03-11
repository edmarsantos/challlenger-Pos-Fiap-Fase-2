package soat_fiap.siaes.infrastructure.gateways.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import soat_fiap.siaes.application.gateways.user.UserGateway;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;
import soat_fiap.siaes.infrastructure.persistence.user.repository.UserJpaRepository;
import soat_fiap.siaes.domain.user.document.Document;
import soat_fiap.siaes.domain.user.document.DocumentFactory;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.List;
import java.util.UUID;

public class UserRepositoryGateway implements UserGateway {
    private final UserJpaRepository userRepository;
    private final PasswordEncoder encoder;

    public UserRepositoryGateway(UserJpaRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    @Override
    @Transactional
    public UserDomain createUser(UserDomain userDomainObj) {
        UserEntity userEntity = UserMapper.toEntity(userDomainObj, encoder);
        UserEntity savedEntity = userRepository.save(userEntity);
        return UserMapper.toDomainObj(savedEntity);
    }

    @Override
    @Transactional
    public UserDomain updateUser(UserDomain userDomainObj) {
        UserEntity userEntity = UserMapper.toEntityUpdate(userDomainObj);
        UserEntity savedEntity = userRepository.save(userEntity);
        return UserMapper.toDomainObj(savedEntity);
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        this.userRepository.deleteById(id);
    }

    @Override
    public UserDomain findById(UUID id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Usuário não encontrado"));
        return UserMapper.toDomainObj(entity);
    }

    @Override
    public PageResponse<UserDomain> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<UserEntity> entityPage = userRepository.findAll(pageable);

        List<UserDomain> users = entityPage.getContent()
                .stream()
                .map(UserMapper::toDomainObj)
                .toList();

        return new PageResponse<>(
                users,
                entityPage.getNumber(),
                entityPage.getSize(),
                entityPage.getTotalElements(),
                entityPage.getTotalPages());
    }

    @Override
    public UserDomain findByDocument(String document) {
        Document doc = DocumentFactory.fromString(document); // CPF/CNPJ etc
        UserEntity entity = userRepository.findByDocument(doc)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException(
                        "Usuário não encontrado documento: " + document));
        return UserMapper.toDomainObj(entity);
    }

    @Override
    public boolean existsByDocumentAndIdNot(String document, UUID id) {
        Document doc = DocumentFactory.fromString(document);
        return this.userRepository.existsByDocumentAndIdNot(doc, id);
    }

    @Override
    public boolean existsByLoginOrDocument(String login, String document) {
        Document doc = DocumentFactory.fromString(document);
        return this.userRepository.existsByLoginOrDocument(login, doc);
    }
}