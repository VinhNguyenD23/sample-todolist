package vn.cloudra.todolist.user.api.dto;

public record UserUpdateRequest(
    String fullName,
    String email,
    String password,
    String status
) {}
