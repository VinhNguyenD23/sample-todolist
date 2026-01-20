package vn.cloudra.todolist.user.api.dto;

import java.time.Instant;

public record UserResponse(
    Long id,
    String fullName,
    String email,
    String status,
    Instant createdAt,
    Instant updatedAt
) {}
