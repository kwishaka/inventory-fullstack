package org.example.controler;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.example.entity.users;
import org.example.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
    private final UserService service;

    public AuthController(UserService service) { this.service = service; }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public users register(@Valid @RequestBody users user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public users login(@Valid @RequestBody LoginRequest request) {
        return service.login(request.email(), request.password(), request.role());
    }

    public record LoginRequest(
            @NotBlank String email,
            @NotBlank String password,
            @NotBlank String role
    ) {}
}
