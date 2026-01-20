package vn.cloudra.todolist.todo.application.command.dto;

import vn.cloudra.todolist.todo.domain.TodoStatus;

public record TodoCreateCommand(
    String title,
    String description,
    TodoStatus status
) {}
