package com.clothingstore.config;

import com.clothingstore.auth.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminBootstrap {
    @Bean
    CommandLineRunner seedAdmin(AppUserRepository users, PasswordEncoder encoder,
                                @Value("${app.admin.username}") String username,
                                @Value("${app.admin.password}") String password) {
        return args -> {
            if (users.findByUsername(username).isEmpty()) {
                AppUser admin = new AppUser();
                admin.setUsername(username); admin.setPasswordHash(encoder.encode(password)); admin.setRole("ADMIN");
                users.save(admin);
            }
        };
    }
}
