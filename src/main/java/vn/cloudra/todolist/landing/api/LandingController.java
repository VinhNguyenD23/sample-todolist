package vn.cloudra.todolist.landing.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import vn.cloudra.todolist.auth.application.query.AuthQueryService;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;

@Controller
@RequiredArgsConstructor
public class LandingController {
    private final AuthQueryService authQueryService;

    @GetMapping("/")
    public String index(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        authQueryService.getSession(session)
            .ifPresentOrElse(
                view -> setAuthAttributes(request, view),
                () -> request.setAttribute("isAuthenticated", false)
            );
        return "landing/index";
    }

    private void setAuthAttributes(HttpServletRequest request, AuthSessionView view) {
        request.setAttribute("isAuthenticated", true);
        request.setAttribute("displayName", view.displayName());
        request.setAttribute("avatarInitials", view.avatarInitials());
    }
}
