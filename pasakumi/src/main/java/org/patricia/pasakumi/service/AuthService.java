package org.patricia.pasakumi.service;

import org.patricia.pasakumi.model.AuthResponse;
import org.patricia.pasakumi.model.LoginRequest;
import org.patricia.pasakumi.model.RegisterRequest;
import org.patricia.pasakumi.model.User;
import org.patricia.pasakumi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public AuthResponse register(RegisterRequest request) {
        // Check if username already exists
        if (userRepository.existsByUsername(request.getUsername())) {
            return new AuthResponse("Username already exists");
        }

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return new AuthResponse("Email already exists");
        }

        // Create new user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        userRepository.save(user);

        // Generate token (simplified - in production use JWT)
        String token = UUID.randomUUID().toString();

        return new AuthResponse(token, user.getUsername(), user.getEmail());
    }

    public AuthResponse login(LoginRequest request) {
        // Find user by username
        Optional<User> userOptional = userRepository.findByUsername(request.getUsername());

        if (userOptional.isEmpty()) {
            return new AuthResponse("Invalid username or password");
        }

        User user = userOptional.get();

        // Verify password
        if (!user.getPassword().equals(request.getPassword())) {
            return new AuthResponse("Invalid username or password");
        }

        // Generate token (simplified - in production use JWT)
        String token = UUID.randomUUID().toString();

        return new AuthResponse(token, user.getUsername(), user.getEmail());
    }

    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
