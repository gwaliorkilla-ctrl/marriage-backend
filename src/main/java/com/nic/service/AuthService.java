package com.nic.service;

import com.nic.dto.LoginRequest;
import com.nic.dto.LoginResponse;
import com.nic.model.Tbllogin;
import com.nic.repository.LoginRepository;
import com.nic.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private LoginRepository loginRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public LoginResponse authenticate(LoginRequest request) {
        Optional<Tbllogin> userOpt = loginRepository.findById(request.getUsername());

        if (userOpt.isPresent()) {
            Tbllogin user = userOpt.get();

            // Plain string password check (as requested)
            if (user.getPass() != null && user.getPass().equals(request.getPassword())) {
                int currentCount = user.getNoLogged() != null ? user.getNoLogged() : 0;
                user.setNoLogged(currentCount + 1);
                user.setMdate(LocalDate.now());
                user.setMtime(LocalTime.now());
                loginRepository.save(user);

                String token = jwtUtil.generateToken(user.getUsername());
                return new LoginResponse(user.getUsername(), token, "Login successful");
            }
        }

        throw new RuntimeException("Invalid username or password");
    }

    public List<Tbllogin> getAllUsers() {
        return loginRepository.findAll();
    }

    public Optional<Tbllogin> getUserByUsername(String username) {
        return loginRepository.findById(username);
    }

    public Tbllogin createUser(Tbllogin userDetails) {
        if (userDetails.getUsername() == null || userDetails.getUsername().isBlank()) {
            throw new RuntimeException("Username is required");
        }
        if (loginRepository.existsById(userDetails.getUsername())) {
            throw new RuntimeException("User already exists with username: " + userDetails.getUsername());
        }
        if (userDetails.getNoLogged() == null) {
            userDetails.setNoLogged(0);
        }
        if (userDetails.getMdate() == null) {
            userDetails.setMdate(LocalDate.now());
        }
        if (userDetails.getMtime() == null) {
            userDetails.setMtime(LocalTime.now());
        }
        return loginRepository.save(userDetails);
    }

    public Tbllogin updateUser(String username, Tbllogin userDetails) {
        Tbllogin user = loginRepository.findById(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));

        if (userDetails.getPass() != null && !userDetails.getPass().isBlank()) {
            user.setPass(userDetails.getPass());
        }
        user.setMuser(userDetails.getMuser());
        user.setMwindow(userDetails.getMwindow());
        if (userDetails.getNoLogged() != null) {
            user.setNoLogged(userDetails.getNoLogged());
        }
        user.setMdate(LocalDate.now());
        user.setMtime(LocalTime.now());

        return loginRepository.save(user);
    }

    public Tbllogin resetLoginCount(String username) {
        Tbllogin user = loginRepository.findById(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));

        user.setNoLogged(0);
        user.setMdate(LocalDate.now());
        user.setMtime(LocalTime.now());
        return loginRepository.save(user);
    }

    public void deleteUser(String username) {
        if (!loginRepository.existsById(username)) {
            throw new RuntimeException("User not found with username: " + username);
        }
        loginRepository.deleteById(username);
    }
}