package vn.cloudra.todolist.todo.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import vn.cloudra.todolist.auth.application.query.AuthQueryService;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;
import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.application.query.TodoQueryService;
import vn.cloudra.todolist.todo.domain.TodoStatus;

@Controller
@RequiredArgsConstructor
public class TodoController {
    private final AuthQueryService authQueryService;
    private final TodoQueryService todoQueryService;

    @GetMapping("/todolist")
    public String todolist(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return authQueryService.getSession(session)
            .map(view -> {
                setAuthAttributes(request, view);
                setTodoAttributes(request);
                return "todo/index";
            })
            .orElse("redirect:/");
    }

    private void setAuthAttributes(HttpServletRequest request, AuthSessionView view) {
        request.setAttribute("isAuthenticated", true);
        request.setAttribute("displayName", view.displayName());
        request.setAttribute("avatarInitials", view.avatarInitials());
    }

    private void setTodoAttributes(HttpServletRequest request) {
        List<TodoResponse> todos = todoQueryService.listTodos();
        Map<TodoStatus, List<TodoResponse>> todoByStatus = new LinkedHashMap<>();
        Map<TodoStatus, String> todoColumnLabels = new LinkedHashMap<>();
        todoColumnLabels.put(TodoStatus.TODO, "TODO");
        todoColumnLabels.put(TodoStatus.READY, "READY");
        todoColumnLabels.put(TodoStatus.IN_PROGRESS, "IN PROGRESS");
        todoColumnLabels.put(TodoStatus.IN_REVIEW, "IN REVIEW");
        todoColumnLabels.put(TodoStatus.IN_TEST, "IN TEST");
        todoColumnLabels.put(TodoStatus.DONE, "DONE");
        todoColumnLabels.put(TodoStatus.BLOCK, "BLOCK");
        for (TodoStatus status : todoColumnLabels.keySet()) {
            List<TodoResponse> filtered = todos.stream()
                .filter(todo -> todo.status() == status)
                .toList();
            todoByStatus.put(status, filtered);
        }
        request.setAttribute("todoColumns", List.copyOf(todoColumnLabels.keySet()));
        request.setAttribute("todoByStatus", todoByStatus);
        request.setAttribute("todoColumnLabels", todoColumnLabels);
    }
}
