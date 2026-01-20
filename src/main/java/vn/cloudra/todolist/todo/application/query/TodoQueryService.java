package vn.cloudra.todolist.todo.application.query;

import java.util.List;
import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.domain.TodoStatus;

public interface TodoQueryService {
    List<TodoResponse> listTodos();

    List<TodoResponse> listTodosByStatus(TodoStatus status);

    TodoResponse getTodo(Long id);
}
