package soat_fiap.siaes.infrastructure.persistence.user.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soat_fiap.siaes.domain.user.document.Document;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByLogin(String login);
    boolean existsByLoginOrDocument(String login, Document document);
    Optional<UserEntity> findByDocument(Document document);
    boolean existsByDocument(Document document);
    UserEntity save(UserEntity user);
    boolean existsById(UUID id);
    void deleteById(UUID id);
    Optional<UserEntity> findById(UUID id);
    Page<UserEntity> findAll(Pageable pageable);

    boolean existsByDocumentAndIdNot(Document doc, UUID id);
}
