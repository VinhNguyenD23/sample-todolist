package vn.cloudra.todolist.user.api.dto;

public record UserCreateRequest(
    String fullName,
    String email,
    String password,
    String status
) {}
