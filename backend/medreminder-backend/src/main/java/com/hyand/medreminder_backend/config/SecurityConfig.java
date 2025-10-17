package com.hyand.medreminder_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // CSRF für REST-APIs deaktivieren
            .csrf(csrf -> csrf.disable())
            // Autorisierung konfigurieren
            .authorizeHttpRequests(auth -> auth
                .anyRequest().authenticated()
            )
            // Basic Auth aktivieren
            .httpBasic(basic -> {});
        return http.build();
    }
}
