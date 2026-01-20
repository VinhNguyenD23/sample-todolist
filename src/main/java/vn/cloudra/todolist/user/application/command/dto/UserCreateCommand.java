package vn.cloudra.todolist.user.application.command.dto;

public record UserCreateCommand(
    String fullName,
    String email,
    String password,
    String status
) {}
