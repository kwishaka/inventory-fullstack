package org.example.service;

import org.example.entity.users;
import org.example.exceptionhandling.ApiException;
import org.example.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository users;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository users) { this.users = users; }

    public users register(users user) {
        if (users.existsByEmailIgnoreCase(user.getEmail()))
            throw new ApiException(HttpStatus.CONFLICT, "An account with this email already exists.");
        user.setId(null);
        user.setRole("employee");
        user.setPassword(encoder.encode(user.getPassword()));
        return users.save(user);
    }

    public users login(String email, String password, String role) {
        users user = users.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid email or password."));
        if (!encoder.matches(password, user.getPassword()) || !role.equals(user.getRole()))
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid credentials for the selected role.");
        return user;
    }

    public void ensureUser(String fullName, String email, String rawPassword, String role) {
        if (users.existsByEmailIgnoreCase(email)) return;
        users u = new users();
        u.setFullName(fullName);
        u.setEmail(email);
        u.setRole(role);
        u.setPassword(encoder.encode(rawPassword));
        users.save(u);
    }
}