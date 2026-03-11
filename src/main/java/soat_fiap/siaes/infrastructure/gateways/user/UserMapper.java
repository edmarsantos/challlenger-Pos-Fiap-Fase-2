package soat_fiap.siaes.infrastructure.gateways.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.infrastructure.persistence.user.entity.RoleEnum;
import soat_fiap.siaes.infrastructure.persistence.user.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(UserDomain userDomainObj, PasswordEncoder encoder) {

        return new UserEntity(
                userDomainObj.getName(),
                userDomainObj.getLogin(),
                encoder.encode(userDomainObj.getPassword()),
                RoleEnum.CLIENT,
                userDomainObj.getDocument(),
                userDomainObj.getEmail());
    }

    public static UserEntity toEntityUpdate(UserDomain userDomainObj) {
        return new UserEntity(
                userDomainObj.getId(),
                userDomainObj.getName(),
                userDomainObj.getLogin(),
                userDomainObj.getPassword(),
                userDomainObj.getEmail(),
                resolveRole(userDomainObj.getRole()),
                userDomainObj.getDocument());
    }

    private static RoleEnum resolveRole(String role) {
        for (RoleEnum r : RoleEnum.values()) {
            if (r.getRole().equalsIgnoreCase(role)) {
                return r;
            }
        }
        return RoleEnum.CLIENT;
    }

    public static UserDomain toDomainObj(UserEntity userEntity) {
        return new UserDomain(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getLogin(),
                userEntity.getPassword(),
                userEntity.getEmail(),
                userEntity.getRole().getRole(),
                userEntity.getDocumentAsString());
    }
}
