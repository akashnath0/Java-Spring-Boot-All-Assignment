package dev.akash.assignment.Controller;

import dev.akash.assignment.Entity.AppUser;
import dev.akash.assignment.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/register")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/user")
    private ResponseEntity<String> registerUser(@RequestBody AppUser user) {
        authService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/admin")
    public ResponseEntity<String> registerAdmin(@RequestBody AppUser user) {
        authService.registerAdmin(user);
        return ResponseEntity.ok("Admin registered successfully");
    }
}
