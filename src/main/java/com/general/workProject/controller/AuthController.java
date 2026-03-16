package com.general.workProject.controller;

import com.general.workProject.dto.LoginRequest;
import com.general.workProject.dto.LoginResponse;
import com.general.workProject.dto.RegisterRequest;
import com.general.workProject.entity.Utente;
import com.general.workProject.repository.UtenteRepository;
import com.general.workProject.security.JwtUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()));

        String username = authentication.getName();
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_USER");

        String token = jwtUtils.generateToken(username);
        return ResponseEntity.ok(new LoginResponse(token, username, role));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        if (utenteRepository.existsByUsername(registerRequest.getUsername())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Username già in uso!"));
        }

        if (utenteRepository.existsByEmail(registerRequest.getEmail())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Email già in uso!"));
        }

        Utente utente = new Utente();
        utente.setUsername(registerRequest.getUsername());
        utente.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        utente.setEmail(registerRequest.getEmail());
        utente.setRuolo(registerRequest.getRuolo() != null ? registerRequest.getRuolo() : "USER");

        utenteRepository.save(utente);

        return ResponseEntity.ok(Map.of("message", "Utente registrato con successo!"));
    }
}