package vn.cloudra.todolist.auth.application.query;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;

public interface AuthQueryService {
    Optional<AuthSessionView> getSession(HttpSession session);
}
