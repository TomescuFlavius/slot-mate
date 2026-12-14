package ro.mycode.app.user.dtos;

import ro.mycode.app.user.model.Role;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        Role role,
        String fullName,
        String phone,
        LocalDateTime createdAt
) {
}
