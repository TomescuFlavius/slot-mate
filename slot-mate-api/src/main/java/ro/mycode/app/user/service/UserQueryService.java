package ro.mycode.app.user.service;

import ro.mycode.app.user.dtos.UserResponse;

import java.util.UUID;

public interface UserQueryService {
    UserResponse getById(UUID userId);
}
