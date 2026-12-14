package ro.mycode.app.user.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.mycode.app.user.dtos.UserResponse;
import ro.mycode.app.user.service.UserQueryServiceImpl;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserQueryServiceImpl userQueryServiceImpl;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(Authentication authentication) {
        UUID userId = (authentication != null && authentication.getPrincipal() instanceof UUID id)
                ? id
                : null;
        return ResponseEntity.ok(userQueryServiceImpl.getById(userId));
    }
}