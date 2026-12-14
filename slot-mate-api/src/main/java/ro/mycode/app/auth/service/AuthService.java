package ro.mycode.app.auth.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.mycode.app.auth.dtos.AuthResponse;
import ro.mycode.app.auth.dtos.LoginRequest;
import ro.mycode.app.auth.dtos.RegisterRequest;
import ro.mycode.app.auth.exceptions.InvalidCredentialsException;
import ro.mycode.app.auth.exceptions.InvalidRegistrationRoleException;
import ro.mycode.app.security.JwtService;
import ro.mycode.app.security.RolePermissions;
import ro.mycode.app.user.exceptions.EmailAlreadyExistsException;
import ro.mycode.app.user.model.Role;
import ro.mycode.app.user.model.User;
import ro.mycode.app.user.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private static final long EXPIRES_IN_SECONDS = 3600L;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (request.role() != Role.CLIENT && request.role() != Role.PROVIDER) {
            throw new InvalidRegistrationRoleException();
        }

        String normalizedEmail = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyExistsException();
        }

        User user = User.builder()
                .email(normalizedEmail)
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(request.role())
                .fullName(request.fullName().trim())
                .phone(request.phone() != null ? request.phone().trim() : null)
                .build();

        User saved = userRepository.save(user);
        log.info("Registered new user with userId={}", saved.getId());

        return buildAuthResponse(saved);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("Failed login attempt for email={}", normalizedEmail);
                    return new InvalidCredentialsException();
                });

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            log.warn("Failed login attempt for email={}", normalizedEmail);
            throw new InvalidCredentialsException();
        }

        log.info("Successful login for userId={}", user.getId());
        return buildAuthResponse(user);
    }

    private AuthResponse buildAuthResponse(User user) {
        String accesToken = jwtService.generateToken(user);
        List<String> permissions = RolePermissions.getPermissionNames(user.getRole());

        return new AuthResponse(
                accesToken,
                "Bearer",
                EXPIRES_IN_SECONDS,
                user.getId(),
                user.getEmail(),
                user.getRole().name(),
                permissions
        );
    }


}
