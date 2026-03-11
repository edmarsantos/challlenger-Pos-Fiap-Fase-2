package soat_fiap.siaes.infrastructure.persistence.user.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import soat_fiap.siaes.domain.user.document.DocumentFactory;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;


import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserJpaRepositoryTest {

    @Autowired
    private UserJpaRepository repository;

    @Test
    void shouldPersistAndFindUserByDocument() {
        UserEntity user = new UserEntity(
                "login",
                "teste.login",
                "123456",
                RoleEnum.CLIENT,
                "39053344705",
                "teste@email.com"
        );

        repository.save(user);

        var found = repository.findByDocument(
                DocumentFactory.fromString("39053344705")
        );

        assertThat(found).isPresent();
        assertThat(found.get().getLogin()).isEqualTo("teste.login");
    }

    @Test
    void shouldReturnTrueWhenLoginOrDocumentExists() {
        UserEntity user = new UserEntity(
                "teste2",
                "teste2.login",
                "123456",
                RoleEnum.CLIENT,
                "11144477735",
                "teste2@email.com"
        );

        repository.save(user);

        boolean exists = repository.existsByLoginOrDocument(
                "teste2.login",
                DocumentFactory.fromString("11144477735")
        );

        assertThat(exists).isTrue();
    }
}
