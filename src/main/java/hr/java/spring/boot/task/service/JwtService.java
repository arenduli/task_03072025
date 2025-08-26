package hr.java.spring.boot.task.service;

import hr.java.spring.boot.task.dto.AuthRequestDTO;
import hr.java.spring.boot.task.dto.JwtResponseDTO;
import org.springframework.stereotype.Service;

// Service for handling JWT authentication and token generation
@Service
public class JwtService {

    public JwtResponseDTO authenticateAndGenerateTokens(AuthRequestDTO authRequest) {
        // Authentication and token generation logic
        return new JwtResponseDTO();
    }
}
