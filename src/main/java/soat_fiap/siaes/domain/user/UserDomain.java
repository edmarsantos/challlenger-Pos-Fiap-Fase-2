package soat_fiap.siaes.domain.user;

import java.util.UUID;

public class UserDomain {

    private final UUID id;
    private String name;
    private String login;
    private String password;
    private String email;
    private String role;
    private String document;

     public UserDomain(
            UUID id,
            String name,
            String login,
            String password,
            String email,
            String role,
            String document
    ) {
        this.id = id;
        this.name = name;
        this.login = login;
        this.password = password;
        this.email = email;
        this.role = role;
        this.document = document;
    }

    public UserDomain(
            String name,
            String login,
            String password,
            String email,
            String role,
            String document
    ) {
        this(UUID.randomUUID(), name, login, password, email, role, document);
    }

    public static UserDomain restore(
            UUID id,
            String name,
            String login,
            String password,
            String email,
            String role,
            String document
    ) {
        return new UserDomain(id, name, login, password, email, role, document);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getDocument() {
        return document;
    }

    public void updateProfile(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void updateCredentials(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public void updateRole(String role) {
        this.role = role;
    }

    public void updateDocument(String document) {
        this.document = document;
    }
}