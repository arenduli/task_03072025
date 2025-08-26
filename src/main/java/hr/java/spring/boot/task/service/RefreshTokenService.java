package hr.java.spring.boot.task.service;

import hr.java.spring.boot.task.dto.JwtResponseDTO;
import hr.java.spring.boot.task.dto.RefreshTokenRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class RefreshTokenService {

    public JwtResponseDTO refreshAccessToken(RefreshTokenRequestDTO refreshTokenRequest) {
        // Refresh token logic
        return new JwtResponseDTO();
    }
}
