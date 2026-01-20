package vn.cloudra.todolist.user.api;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.cloudra.todolist.user.api.dto.UserCreateRequest;
import vn.cloudra.todolist.user.api.dto.UserResponse;
import vn.cloudra.todolist.user.api.dto.UserUpdateRequest;
import vn.cloudra.todolist.user.application.command.UserCommandService;
import vn.cloudra.todolist.user.application.command.dto.UserCreateCommand;
import vn.cloudra.todolist.user.application.command.dto.UserUpdateCommand;
import vn.cloudra.todolist.user.application.query.UserQueryService;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserCommandService userCommandService;
    private final UserQueryService userQueryService;

    @GetMapping
    public List<UserResponse> listUsers() {
        return userQueryService.listUsers();
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        return userQueryService.getUser(id);
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserCreateRequest request) {
        UserResponse created = userCommandService.createUser(toCreateCommand(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UserUpdateRequest request) {
        return userCommandService.updateUser(id, toUpdateCommand(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userCommandService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    private UserCreateCommand toCreateCommand(UserCreateRequest request) {
        return new UserCreateCommand(
            request.fullName(),
            request.email(),
            request.password(),
            request.status()
        );
    }

    private UserUpdateCommand toUpdateCommand(UserUpdateRequest request) {
        return new UserUpdateCommand(
            request.fullName(),
            request.email(),
            request.password(),
            request.status()
        );
    }
}
