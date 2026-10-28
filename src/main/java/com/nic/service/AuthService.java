package com.nic.service;

import com.nic.dto.LoginRequest;
import com.nic.dto.LoginResponse;
import com.nic.model.Tbllogin;
import com.nic.repository.LoginRepository;
import com.nic.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
                String token = jwtUtil.generateToken(user.getUsername());
                return new LoginResponse(user.getUsername(), token, "Login successful");
            }
        }
        
        throw new RuntimeException("Invalid username or password");
    }
}