package soat_fiap.siaes.interfaces.user;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import soat_fiap.siaes.application.useCase.user.*;
import soat_fiap.siaes.domain.user.UserDomain;
import soat_fiap.siaes.interfaces.user.dto.CreateUserRequest;
import soat_fiap.siaes.interfaces.user.dto.UpdateUserRequest;
import soat_fiap.siaes.interfaces.user.dto.UserDTOMapper;
import soat_fiap.siaes.interfaces.user.dto.UserResponse;

import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@Tag(name = "User")
@SecurityRequirement(name = "bearer-key")
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final FindAllUserUseCase findAllUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final FindByDocumentUseCase findByDocumentUseCase;
    private final UserDTOMapper userDTOMapper;

    public UserController(CreateUserUseCase createUserUseCase, UpdateUserUseCase updateUserUseCase, FindAllUserUseCase findAllUserUseCase, DeleteUserUseCase deleteUserUseCase, FindByDocumentUseCase findByDocumentUseCase, UserDTOMapper userDTOMapper) {
        this.createUserUseCase = createUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.findAllUserUseCase = findAllUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.findByDocumentUseCase = findByDocumentUseCase;
        this.userDTOMapper = userDTOMapper;
    }

    @GetMapping
    public ResponseEntity<PageResponse<UserResponse>> listUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PageResponse<UserDomain> pageResult =
                findAllUserUseCase.execute(page, size);

        PageResponse<UserResponse> response = new PageResponse<>(
                pageResult.content()
                        .stream()
                        .map(userDTOMapper::toResponse)
                        .toList(),
                pageResult.number(),
                pageResult.size(),
                pageResult.totalElements(),
                pageResult.totalPages()
        );
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @GetMapping("/{document}/document")
    public ResponseEntity<UserResponse> findByDocument(@PathVariable String document) {
        UserDomain user = findByDocumentUseCase.execute(document);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userDTOMapper.toResponse(user));
    }

    @PostMapping
    public ResponseEntity<UserResponse> save(@RequestBody @Valid CreateUserRequest request) {
        UserDomain userBusinessObj = userDTOMapper.toUser(request);
        UserDomain user = createUserUseCase.execute(userBusinessObj);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userDTOMapper.toResponse(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserResponse> deleteById(@PathVariable UUID id) {
        deleteUserUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable UUID id, @RequestBody @Valid UpdateUserRequest request) {
        UserDomain user = updateUserUseCase.execute(id, request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userDTOMapper.toResponse(user));
    }

}