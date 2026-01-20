package vn.cloudra.todolist.todo.api.dto;

import java.time.Instant;
import vn.cloudra.todolist.todo.domain.TodoStatus;

public record TodoResponse(
    Long id,
    String title,
    String description,
    TodoStatus status,
    Instant createdAt,
    Instant updatedAt
) {}
