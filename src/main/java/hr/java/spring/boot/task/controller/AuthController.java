package hr.java.spring.boot.task.controller;

import hr.java.spring.boot.task.dto.AuthRequestDTO;
import hr.java.spring.boot.task.dto.JwtResponseDTO;
import hr.java.spring.boot.task.dto.RefreshTokenRequestDTO;
import hr.java.spring.boot.task.service.JwtService;
import hr.java.spring.boot.task.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// controller for handling user authentication (login) and token refresh
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthController(JwtService jwtService, RefreshTokenService refreshTokenService) {
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDTO> login(@RequestBody AuthRequestDTO authRequest) {
        return ResponseEntity.ok(jwtService.authenticateAndGenerateTokens(authRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponseDTO> refreshAccessToken(@RequestBody RefreshTokenRequestDTO refreshTokenRequest) {
        return ResponseEntity.ok(refreshTokenService.refreshAccessToken(refreshTokenRequest));
    }
}