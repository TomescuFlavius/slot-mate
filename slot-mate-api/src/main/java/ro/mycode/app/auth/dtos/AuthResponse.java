package ro.mycode.app.auth.dtos;

import java.util.List;
import java.util.UUID;

public record AuthResponse(
        String accesToken,
        String tokenType,
        long expiresIn,
        UUID userId,
        String email,
        String role,
        List<String> permissions
) {
}
