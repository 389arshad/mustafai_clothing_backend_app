package com.clothingstore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;
import java.util.Arrays;

@Configuration @EnableWebSecurity
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter) throws Exception {
        return http.csrf(csrf -> csrf.disable()).cors(cors -> {}).sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/sarees/**", "/api/suits/**", "/api/suit-pieces/**", "/api/panties/**", "/api/bras/**", "/api/dupattas/**", "/api/products/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/suits/*/parts", "/api/suits/*/parts/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/sarees/*/matching", "/api/sarees/*/matching/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/suits/*/parts", "/api/suits/*/parts/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/suits/*/parts/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/suits/*/parts/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/sarees/**", "/api/suits/**", "/api/suit-pieces/**", "/api/panties/**", "/api/bras/**", "/api/dupattas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/sarees/**", "/api/suits/**", "/api/suit-pieces/**", "/api/panties/**", "/api/bras/**", "/api/dupattas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/sarees/**", "/api/suits/**", "/api/suit-pieces/**", "/api/panties/**", "/api/bras/**", "/api/dupattas/**").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).build();
    }
    @Bean
    CorsConfigurationSource corsConfigurationSource(@Value("${app.cors.allowed-origins}") String origins) {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(Arrays.stream(origins.split(",")).map(String::trim).toList());
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
        config.setMaxAge(3600L);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
