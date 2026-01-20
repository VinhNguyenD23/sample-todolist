package vn.cloudra.todolist.user.application.command.dto;

public record UserUpdateCommand(
    String fullName,
    String email,
    String password,
    String status
) {}
