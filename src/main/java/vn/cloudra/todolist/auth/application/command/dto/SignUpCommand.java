package vn.cloudra.todolist.auth.application.command.dto;

public record SignUpCommand(
    String fullName,
    String email,
    String password
) {}
