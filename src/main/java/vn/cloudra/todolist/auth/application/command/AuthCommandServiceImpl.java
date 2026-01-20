package vn.cloudra.todolist.auth.application.command;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.cloudra.todolist.auth.application.command.dto.LoginCommand;
import vn.cloudra.todolist.auth.application.command.dto.SignUpCommand;
import vn.cloudra.todolist.auth.application.exception.EmailAlreadyExistsException;
import vn.cloudra.todolist.auth.application.exception.InvalidCredentialsException;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;
import vn.cloudra.todolist.user.domain.User;
import vn.cloudra.todolist.user.infra.UserRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthCommandServiceImpl implements AuthCommandService {
    private final UserRepository userRepository;

    @Override
    public AuthSessionView signUp(SignUpCommand command) {
        String email = normalize(command.email());
        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException(email);
        }

        User user = new User();
        user.setFullName(normalize(command.fullName()));
        user.setEmail(email);
        user.setPassword(command.password());
        user.setStatus("ACTIVE");

        User saved = userRepository.save(user);
        return toSessionView(saved);
    }

    @Override
    public AuthSessionView login(LoginCommand command) {
        String email = normalize(command.email());
        User user = userRepository.findByEmail(email).orElseThrow(InvalidCredentialsException::new);
        if (!safeEquals(user.getPassword(), command.password())) {
            throw new InvalidCredentialsException();
        }
        return toSessionView(user);
    }

    private AuthSessionView toSessionView(User user) {
        String displayName = normalize(user.getFullName());
        return new AuthSessionView(user.getId(), displayName, toInitials(displayName));
    }

    private String toInitials(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return "TD";
        }
        String[] parts = fullName.trim().split("\\s+");
        if (parts.length >= 2) {
            return (parts[0].substring(0, 1) + parts[1].substring(0, 1)).toUpperCase();
        }
        return fullName.substring(0, 1).toUpperCase();
    }

    private boolean safeEquals(String left, String right) {
        return left != null && left.equals(right);
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value.trim();
    }
}
