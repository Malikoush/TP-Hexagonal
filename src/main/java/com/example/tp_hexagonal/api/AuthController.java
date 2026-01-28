package com.example.tp_hexagonal.api;

import com.example.tp_hexagonal.app.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            System.out.println("🔐 Login attempt - Username: " + request.getUsername() + ", Password: " + request.getPassword());
            
            String token = authService.login(request.getUsername(), request.getPassword());
            return ResponseEntity.ok(new LoginResponse(token));
        } catch (RuntimeException e) {
            System.out.println("❌ Login failed: " + e.getMessage());
            
            ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.UNAUTHORIZED);
            pd.setTitle("Authentication Failed");
            pd.setDetail("Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(pd);
        }
    }
}
