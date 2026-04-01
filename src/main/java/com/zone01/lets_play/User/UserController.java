package com.zone01.lets_play.User;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zone01.lets_play.Config.JwtService;

@RestController
public class UserController {


    private final UserService userService;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

    Auth(UserService userService, BCryptPasswordEncoder encoder, JwtService jwtService) {
        this.userService = userService;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @GetMapping("/users")
    public ResponseEntity<Map<String, String>>GetUsers(){
        return null;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody RegisterDto data) {
        if (!data.name().matches("[A-Za-z]+")) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username should contain only letters"));
        }
        userService.saveUser(data);
        return ResponseEntity
                .status(201)
                .body(Map.of("created", data.name() + " registered successfully!"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody data) {
        User user = userService.getUserByName(data.username());
        if (user == null || !encoder.matches(data.password(), user.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid password or User"));
        }

        String token = jwtService.generateToken(user);
        return ResponseEntity.ok(Map.of("token", token));
    }
    
}
