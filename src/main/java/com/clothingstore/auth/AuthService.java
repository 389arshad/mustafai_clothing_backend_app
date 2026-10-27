package com.clothingstore.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class AuthService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    public AuthService(AppUserRepository users, PasswordEncoder encoder, JwtService jwtService) {
        this.users = users; this.encoder = encoder; this.jwtService = jwtService;
    }
    @Transactional
    public AuthResponse login(LoginRequest request) {
        AppUser user = users.findByUsername(request.username()).orElseThrow(() -> new InvalidCredentialsException());
        if (!encoder.matches(request.password(), user.getPasswordHash())) throw new InvalidCredentialsException();
        String sessionId = UUID.randomUUID().toString();
        user.setActiveSessionId(sessionId);
        return new AuthResponse(jwtService.generate(user, sessionId), jwtService.expirationSeconds());
    }
    @Transactional
    public void logout(String username, String sessionId) {
        users.findByUsername(username).filter(user -> sessionId.equals(user.getActiveSessionId()))
                .ifPresent(user -> user.setActiveSessionId(null));
    }
}
