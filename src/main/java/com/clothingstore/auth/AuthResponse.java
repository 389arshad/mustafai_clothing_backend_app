package com.clothingstore.auth;

public record AuthResponse(String token, long expiresInSeconds) { }
