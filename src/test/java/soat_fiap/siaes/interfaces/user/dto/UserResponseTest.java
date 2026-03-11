package soat_fiap.siaes.interfaces.user.dto;

import org.junit.jupiter.api.Test;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserResponseTest {

    @Test
    void shouldCreateUserResponseFromUserEntity() {
        UUID userId = UUID.randomUUID();
        UserEntity userEntity = new UserEntity(
                userId,
                "John Doe",
                "johndoe",
                "password123",
                "john@example.com",
                RoleEnum.CLIENT,
                "930.488.160-97");

        UserResponse response = new UserResponse(userEntity);

        assertEquals(userId.toString(), response.id());
        assertEquals("John Doe", response.name());
        assertEquals("johndoe", response.login());
        assertEquals("CLIENT", response.role());
        assertEquals("930.488.160-97", response.document());
        assertEquals("john@example.com", response.email());
    }

    @Test
    void shouldCreateUserResponseFromUserDomain() {
        UUID userId = UUID.randomUUID();
        UserDomain userDomain = new UserDomain(
                userId,
                "Jane Smith",
                "janesmith",
                "password456",
                "jane@example.com",
                "ADMIN",
                "986.467.410-28");

        UserResponse response = new UserResponse(userDomain);

        assertEquals(userId.toString(), response.id());
        assertEquals("Jane Smith", response.name());
        assertEquals("janesmith", response.login());
        assertEquals("ADMIN", response.role());
        assertEquals("986.467.410-28", response.document());
        assertEquals("jane@example.com", response.email());
    }

    @Test
    void shouldConvertRoleEnumToStringFromUserEntity() {
        UserEntity userEntity = new UserEntity(
                UUID.randomUUID(),
                "Collaborator User",
                "collabuser",
                "password789",
                "collab@example.com",
                RoleEnum.COLLABORATOR,
                "239.413.650-29");

        UserResponse response = new UserResponse(userEntity);

        assertEquals("COLLABORATOR", response.role());
    }

    @Test
    void shouldPreserveAllFieldsFromUserEntity() {
        UUID userId = UUID.randomUUID();
        UserEntity userEntity = new UserEntity(
                userId,
                "Test User",
                "testuser",
                "testpass",
                "test@test.com",
                RoleEnum.ADMIN,
                "27.295.338/0001-74");

        UserResponse response = new UserResponse(userEntity);

        assertNotNull(response.id());
        assertNotNull(response.name());
        assertNotNull(response.login());
        assertNotNull(response.role());
        assertNotNull(response.document());
        assertNotNull(response.email());
    }

    @Test
    void shouldPreserveAllFieldsFromUserDomain() {
        UUID userId = UUID.randomUUID();
        UserDomain userDomain = new UserDomain(
                userId,
                "Domain User",
                "domainuser",
                "domainpass",
                "domain@test.com",
                "CLIENT",
                "930.488.160-97");

        UserResponse response = new UserResponse(userDomain);

        assertNotNull(response.id());
        assertNotNull(response.name());
        assertNotNull(response.login());
        assertNotNull(response.role());
        assertNotNull(response.document());
        assertNotNull(response.email());
    }
}
