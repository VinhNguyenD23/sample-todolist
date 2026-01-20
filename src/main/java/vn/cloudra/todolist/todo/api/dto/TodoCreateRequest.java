package vn.cloudra.todolist.todo.api.dto;

import vn.cloudra.todolist.todo.domain.TodoStatus;

public record TodoCreateRequest(
    String title,
    String description,
    TodoStatus status
) {}
