package vn.cloudra.todolist.todo.application.command;

import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.application.command.dto.TodoCreateCommand;
import vn.cloudra.todolist.todo.application.command.dto.TodoUpdateCommand;

public interface TodoCommandService {
    TodoResponse createTodo(TodoCreateCommand command);

    TodoResponse updateTodo(Long id, TodoUpdateCommand command);

    void deleteTodo(Long id);
}
