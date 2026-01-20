package vn.cloudra.todolist.user.application;

import vn.cloudra.todolist.user.api.dto.UserResponse;
import vn.cloudra.todolist.user.domain.User;

public final class UserMapper {
    private UserMapper() {}

    public static UserResponse toResponse(User user) {
        return new UserResponse(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getStatus(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }
}
