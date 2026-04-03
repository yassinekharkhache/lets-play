package com.zone01.lets_play.User;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.zone01.lets_play.Config.JwtService;
import com.zone01.lets_play.User.Dtos.LoginRequest;
import com.zone01.lets_play.User.Dtos.RegisterRequest;

@RestController
public class UserController {

    private final UserService userService;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

    UserController(UserService userService, BCryptPasswordEncoder encoder, JwtService jwtService) {
        this.userService = userService;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @GetMapping("/users")
    public ResponseEntity<?> getUsers() {
        var users = userService.getAllUsers();

        if (users == null) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "internal server error"));
        }

        return ResponseEntity.ok(users);
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody RegisterRequest data) {
        if (!data.Username().matches("[A-Za-z]+")) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username should contain only letters"));
        }

        User user = userService.AddUser(data.toEntity());
        if (user == null) {
            return ResponseEntity.status(500).body(Map.of("error", "internal server error"));
        }
        return ResponseEntity
                .status(201)
                .body(Map.of("created", data.Username() + " registered successfully!"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@Valid @RequestBody LoginRequest data) {
        User user = userService.getUserByEmail(data.Email());
        if (user == null || !encoder.matches(data.password(), user.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid password or Email"));
        }

        String token = jwtService.generateToken(user);
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PatchMapping("/users")
    public ResponseEntity<?> updateUserField(
            @RequestBody Map<String, Object> updates,
            @AuthenticationPrincipal User user
        ) {
        try {
            User updatedUser = userService.updateUserField(user.getId(),updates);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            return ResponseEntity.status(503).body("Service unavailable");
        }
    }
}
