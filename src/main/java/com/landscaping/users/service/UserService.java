package com.landscaping.users.service;

import com.landscaping.dto.CreateUserRequest;
import com.landscaping.dto.UserResponse;
import com.landscaping.repository.UserRepository;
import com.landscaping.users.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public UserResponse create(@Valid CreateUserRequest request) {
        User user = new User(request);
        user = userRepository.save(user);

        // TODO

        return new UserResponse(user);
    }
}
