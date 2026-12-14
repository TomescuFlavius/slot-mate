package ro.mycode.app.user.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.mycode.app.user.dtos.UserResponse;
import ro.mycode.app.user.model.User;
import ro.mycode.app.user.repository.UserRepository;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserQueryServiceImpl {
    private final UserRepository userRepository;

    @Transactional()
    public UserResponse getById(UUID userId) {
        if (userId == null) {
            throw new NoSuchElementException("Authenticated user ID is missing.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + userId));

        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                user.getFullName(),
                user.getPhone(),
                user.getCreatedAt()
        );
    }
}
