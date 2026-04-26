package org.mental_management_center.mmc.config.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityApiConfig {

    @Bean
    @Order(1) // Пріоритет №1: Спочатку перевіряємо, чи це запит до API
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/**") // Тільки для префіксу /api/
                .csrf(csrf -> csrf.disable()) // Для REST API CSRF зазвичай вимикають
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll() // Дозволяємо вхід/реєстрацію
                        .anyRequest().authenticated() // Все інше — тільки з паролем
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            // Замість редиректу на сторінку логіну, просто кажемо 401
                            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
                        })
                );

        return http.build();
    }
}