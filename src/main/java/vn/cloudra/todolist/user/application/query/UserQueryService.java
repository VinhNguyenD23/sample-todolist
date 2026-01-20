package vn.cloudra.todolist.user.application.query;

import java.util.List;
import vn.cloudra.todolist.user.api.dto.UserResponse;

public interface UserQueryService {
    List<UserResponse> listUsers();

    UserResponse getUser(Long id);
}
