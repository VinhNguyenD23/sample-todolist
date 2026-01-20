package vn.cloudra.todolist.todo.application.query;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.application.TodoMapper;
import vn.cloudra.todolist.todo.application.exception.TodoNotFoundException;
import vn.cloudra.todolist.todo.domain.Todo;
import vn.cloudra.todolist.todo.domain.TodoStatus;
import vn.cloudra.todolist.todo.infra.TodoRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TodoQueryServiceImpl implements TodoQueryService {
    private final TodoRepository todoRepository;

    @Override
    public List<TodoResponse> listTodos() {
        return todoRepository.findAll().stream()
            .map(TodoMapper::toResponse)
            .toList();
    }

    @Override
    public List<TodoResponse> listTodosByStatus(TodoStatus status) {
        return todoRepository.findAllByStatus(status).stream()
            .map(TodoMapper::toResponse)
            .toList();
    }

    @Override
    public TodoResponse getTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
        return TodoMapper.toResponse(todo);
    }
}
