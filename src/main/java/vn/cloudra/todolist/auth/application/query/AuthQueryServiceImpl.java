package vn.cloudra.todolist.auth.application.query;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.stereotype.Service;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;

@Service
public class AuthQueryServiceImpl implements AuthQueryService {
    @Override
    public Optional<AuthSessionView> getSession(HttpSession session) {
        if (session == null) {
            return Optional.empty();
        }
        boolean isAuthenticated = Boolean.TRUE.equals(session.getAttribute("isAuthenticated"));
        if (!isAuthenticated) {
            return Optional.empty();
        }
        Long userId = toLong(session.getAttribute("userId"));
        String displayName = toStringValue(session.getAttribute("displayName"), "Bạn");
        String initials = toStringValue(session.getAttribute("avatarInitials"), toInitials(displayName));
        return Optional.of(new AuthSessionView(userId, displayName, initials));
    }

    private String toInitials(String displayName) {
        if (displayName == null || displayName.isBlank()) {
            return "TD";
        }
        String[] parts = displayName.trim().split("\\s+");
        if (parts.length >= 2) {
            return (parts[0].substring(0, 1) + parts[1].substring(0, 1)).toUpperCase();
        }
        return displayName.substring(0, 1).toUpperCase();
    }

    private Long toLong(Object value) {
        if (value instanceof Long id) {
            return id;
        }
        if (value instanceof Integer id) {
            return id.longValue();
        }
        return null;
    }

    private String toStringValue(Object value, String fallback) {
        if (value instanceof String text && !text.isBlank()) {
            return text;
        }
        return fallback;
    }
}
