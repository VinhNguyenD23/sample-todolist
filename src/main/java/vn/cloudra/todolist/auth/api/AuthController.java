package vn.cloudra.todolist.auth.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import vn.cloudra.todolist.auth.application.command.AuthCommandService;
import vn.cloudra.todolist.auth.application.command.dto.LoginCommand;
import vn.cloudra.todolist.auth.application.command.dto.SignUpCommand;
import vn.cloudra.todolist.auth.application.query.AuthQueryService;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final AuthCommandService authCommandService;
    private final AuthQueryService authQueryService;

    @GetMapping("/login")
    public String login(HttpServletRequest request) {
        if (hasSession(request)) {
            return "redirect:/todolist";
        }
        request.setAttribute("isAuthenticated", false);
        return "auth/login";
    }

    @GetMapping("/signup")
    public String signup(HttpServletRequest request) {
        if (hasSession(request)) {
            return "redirect:/todolist";
        }
        request.setAttribute("isAuthenticated", false);
        return "auth/signup";
    }

    @PostMapping("/login")
    public String doLogin(
        HttpServletRequest request,
        @RequestParam String email,
        @RequestParam String password
    ) {
        AuthSessionView view = authCommandService.login(new LoginCommand(email, password));
        bindSession(request, view);
        return "redirect:/todolist";
    }

    @PostMapping("/signup")
    public String doSignup(
        HttpServletRequest request,
        @RequestParam String fullName,
        @RequestParam String email,
        @RequestParam String password
    ) {
        AuthSessionView view = authCommandService.signUp(new SignUpCommand(fullName, email, password));
        bindSession(request, view);
        return "redirect:/todolist";
    }

    private boolean hasSession(HttpServletRequest request) {
        return authQueryService.getSession(request.getSession(false)).isPresent();
    }

    private void bindSession(HttpServletRequest request, AuthSessionView view) {
        HttpSession session = request.getSession(true);
        session.setAttribute("isAuthenticated", true);
        session.setAttribute("userId", view.userId());
        session.setAttribute("displayName", view.displayName());
        session.setAttribute("avatarInitials", view.avatarInitials());
    }
}
