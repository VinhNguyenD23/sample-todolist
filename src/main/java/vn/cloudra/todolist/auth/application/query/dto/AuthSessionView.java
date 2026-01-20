package vn.cloudra.todolist.auth.application.query.dto;

public record AuthSessionView(
    Long userId,
    String displayName,
    String avatarInitials
) {}
