package vn.cloudra.todolist.todo.api;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.cloudra.todolist.todo.api.dto.TodoCreateRequest;
import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.api.dto.TodoUpdateRequest;
import vn.cloudra.todolist.todo.application.command.TodoCommandService;
import vn.cloudra.todolist.todo.application.command.dto.TodoCreateCommand;
import vn.cloudra.todolist.todo.application.command.dto.TodoUpdateCommand;
import vn.cloudra.todolist.todo.application.query.TodoQueryService;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoRestController {
    private final TodoCommandService todoCommandService;
    private final TodoQueryService todoQueryService;

    @GetMapping
    public List<TodoResponse> listTodos() {
        return todoQueryService.listTodos();
    }

    @GetMapping("/{id}")
    public TodoResponse getTodo(@PathVariable Long id) {
        return todoQueryService.getTodo(id);
    }

    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(@RequestBody TodoCreateRequest request) {
        TodoResponse created = todoCommandService.createTodo(toCreateCommand(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public TodoResponse updateTodo(@PathVariable Long id, @RequestBody TodoUpdateRequest request) {
        return todoCommandService.updateTodo(id, toUpdateCommand(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoCommandService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }

    private TodoCreateCommand toCreateCommand(TodoCreateRequest request) {
        return new TodoCreateCommand(
            request.title(),
            request.description(),
            request.status()
        );
    }

    private TodoUpdateCommand toUpdateCommand(TodoUpdateRequest request) {
        return new TodoUpdateCommand(
            request.title(),
            request.description(),
            request.status()
        );
    }
}
