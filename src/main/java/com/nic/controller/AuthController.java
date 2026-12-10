package com.nic.controller;

import com.nic.dto.LoginRequest;
import com.nic.dto.LoginResponse;
import com.nic.model.Tbllogin;
import com.nic.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    public record UserSummary(
            String username,
            LocalDate mdate,
            LocalTime mtime,
            String muser,
            String mwindow,
            Integer noLogged
    ) {}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.authenticate(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @GetMapping("/users")
    public List<UserSummary> getAllUsers() {
        return authService.getAllUsers().stream()
                .map(this::toUserSummary)
                .toList();
    }

    @GetMapping("/users/{username}")
    public ResponseEntity<?> getUserByUsername(@PathVariable("username") String username) {
        return authService.getUserByUsername(username)
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok(toUserSummary(user)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("User not found with username: " + username));
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody Tbllogin user) {
        try {
            Tbllogin created = authService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(toUserSummary(created));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/users/{username}")
    public ResponseEntity<?> updateUser(
            @PathVariable("username") String username,
            @RequestBody Tbllogin userDetails) {
        try {
            Tbllogin updated = authService.updateUser(username, userDetails);
            return ResponseEntity.ok(toUserSummary(updated));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PatchMapping("/users/{username}/reset-login-count")
    public ResponseEntity<?> resetLoginCount(@PathVariable("username") String username) {
        try {
            Tbllogin updated = authService.resetLoginCount(username);
            return ResponseEntity.ok(toUserSummary(updated));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/users/{username}")
    public ResponseEntity<?> deleteUser(@PathVariable("username") String username) {
        try {
            authService.deleteUser(username);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    private UserSummary toUserSummary(Tbllogin user) {
        return new UserSummary(
                user.getUsername(),
                user.getMdate(),
                user.getMtime(),
                user.getMuser(),
                user.getMwindow(),
                user.getNoLogged()
        );
    }
}