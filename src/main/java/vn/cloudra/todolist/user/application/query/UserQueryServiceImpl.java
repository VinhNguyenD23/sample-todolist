package vn.cloudra.todolist.user.application.query;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.cloudra.todolist.user.api.dto.UserResponse;
import vn.cloudra.todolist.user.application.UserMapper;
import vn.cloudra.todolist.user.application.exception.UserNotFoundException;
import vn.cloudra.todolist.user.domain.User;
import vn.cloudra.todolist.user.infra.UserRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryServiceImpl implements UserQueryService {
    private final UserRepository userRepository;

    @Override
    public List<UserResponse> listUsers() {
        return userRepository.findAll().stream()
            .map(UserMapper::toResponse)
            .toList();
    }

    @Override
    public UserResponse getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        return UserMapper.toResponse(user);
    }
}
