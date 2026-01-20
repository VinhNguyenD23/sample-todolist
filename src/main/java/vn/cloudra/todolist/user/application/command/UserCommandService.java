package vn.cloudra.todolist.user.application.command;

import vn.cloudra.todolist.user.api.dto.UserResponse;
import vn.cloudra.todolist.user.application.command.dto.UserCreateCommand;
import vn.cloudra.todolist.user.application.command.dto.UserUpdateCommand;

public interface UserCommandService {
    UserResponse createUser(UserCreateCommand command);

    UserResponse updateUser(Long id, UserUpdateCommand command);

    void deleteUser(Long id);
}
