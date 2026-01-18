package com.dhij.app.com.dhij.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf-> csrf.disable()) // Disable CSRF for testing purposes
            .authorizeHttpRequests(auth->auth.anyRequest().permitAll())
            
            .formLogin(form -> form.disable())
            .headers(headers->headers.frameOptions(frame-> frame.disable()))
            ; // Disable login page
        return http.build();
    }
}