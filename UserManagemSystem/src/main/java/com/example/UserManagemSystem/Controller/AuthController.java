package com.example.UserManagemSystem.Controller;

import com.example.UserManagemSystem.Model.User;
import com.example.UserManagemSystem.Repository.UserRepository;
import com.example.UserManagemSystem.security.JwtUtil;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public User register(@RequestBody AuthRequest req) {
        if (userRepository.existsById(req.username)) throw new RuntimeException("User exists");
        User u = new User();
        u.setUsername(req.username);
        u.setPassword(encoder.encode(req.password));
        u.setRole(req.role != null ? req.role : "ADMIN");
        return userRepository.save(u);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        User user = userRepository.findById(req.username).orElseThrow(() -> new RuntimeException("User not found"));
        if (!encoder.matches(req.password, user.getPassword())) throw new RuntimeException("Invalid password");

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(user.getUsername(), user.getRole(), token);
    }

    @Data
    static class AuthRequest { String username; String password; String role; }

    @Data
    static class AuthResponse { String username; String role; String token;
        public AuthResponse(String u, String r, String t){ this.username=u; this.role=r; this.token=t; }
    }
}
