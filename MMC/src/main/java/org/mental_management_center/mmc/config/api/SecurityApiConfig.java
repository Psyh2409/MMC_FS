package org.mental_management_center.mmc.config.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

@Configuration
public class SecurityApiConfig {

    @Bean
    @Order(1)
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/**")
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();
                    config.setAllowedOrigins(List.of("http://localhost:4200"));
                    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                    config.setAllowedHeaders(List.of("*"));
                    config.setAllowCredentials(true); // КРИТИЧНО для сесії
                    return config;
                }))
                .authorizeHttpRequests(auth -> auth
                        // 1. Дозволяємо перевірку статусу логіну
                        .requestMatchers("/api/auth/**").permitAll()
                        // 2. Дозволяємо рубрикатор та тизери для всіх
                        .requestMatchers("/api/v1/articles/categories", "/api/v1/articles/teasers", "/api/v1/articles/category/*/teasers").permitAll()

                        // Тільки для Терапевтів та Адмінів (Журнал сесій)
                        // Spring автоматично додасть "ROLE_", тому пишемо просто назву з Enum
                        .requestMatchers("/api/v1/sessions/**").hasAnyRole("THERAPIST", "ADMIN")
                        // 3. ВСІ ІНШІ запити до статей (самі тексти та коментарі) — ТІЛЬКИ АВТОРИЗОВАНИМ!
                        .requestMatchers("/api/v1/articles/**").authenticated()
                        .anyRequest().authenticated()
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
                        })
                );

        return http.build();
    }
}