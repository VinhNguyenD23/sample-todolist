package vn.cloudra.todolist.auth.application.command.dto;

public record LoginCommand(
    String email,
    String password
) {}
