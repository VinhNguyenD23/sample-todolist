package vn.cloudra.todolist.user.application.command;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.cloudra.todolist.user.api.dto.UserResponse;
import vn.cloudra.todolist.user.application.UserMapper;
import vn.cloudra.todolist.user.application.command.dto.UserCreateCommand;
import vn.cloudra.todolist.user.application.command.dto.UserUpdateCommand;
import vn.cloudra.todolist.user.application.exception.UserNotFoundException;
import vn.cloudra.todolist.user.domain.User;
import vn.cloudra.todolist.user.infra.UserRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandServiceImpl implements UserCommandService {
    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(UserCreateCommand command) {
        User user = new User();
        user.setFullName(command.fullName());
        user.setEmail(command.email());
        user.setPassword(command.password());
        user.setStatus(normalizeStatus(command.status()));
        return UserMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse updateUser(Long id, UserUpdateCommand command) {
        User user = findUser(id);
        if (command.fullName() != null) {
            user.setFullName(command.fullName());
        }
        if (command.email() != null) {
            user.setEmail(command.email());
        }
        if (command.password() != null) {
            user.setPassword(command.password());
        }
        if (command.status() != null) {
            user.setStatus(normalizeStatus(command.status()));
        }
        return UserMapper.toResponse(user);
    }

    @Override
    public void deleteUser(Long id) {
        User user = findUser(id);
        userRepository.delete(user);
    }

    private User findUser(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    private String normalizeStatus(String status) {
        if (status == null || status.isBlank()) {
            return "ACTIVE";
        }
        return status.trim();
    }
}
