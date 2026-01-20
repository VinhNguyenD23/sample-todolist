package vn.cloudra.todolist.todo.application;

import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.domain.Todo;

public final class TodoMapper {
    private TodoMapper() {}

    public static TodoResponse toResponse(Todo todo) {
        return new TodoResponse(
            todo.getId(),
            todo.getTitle(),
            todo.getDescription(),
            todo.getStatus(),
            todo.getCreatedAt(),
            todo.getUpdatedAt()
        );
    }
}
