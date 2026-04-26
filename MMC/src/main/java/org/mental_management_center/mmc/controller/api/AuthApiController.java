package org.mental_management_center.mmc.controller.api;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mental_management_center.mmc.dto.api.RegisterRequestDto;
import org.mental_management_center.mmc.model.RoleBit;
import org.mental_management_center.mmc.model.User;
import org.mental_management_center.mmc.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/auth") // Всі запити від Angular будуть починатися з /api/
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200") // <--- ДОДАЙ ЦЕЙ РЯДОК!
public class AuthApiController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AuthApiController.class);
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDto dto) {
        log.info("API: Початок реєстрації для {}", dto.email());

        try {
            // Використовуємо твій існуючий конструктор з User.java
            // initialRole ставимо READER (або null, бо в сервісі є перевірка)
            User newUser = new User(dto.name(), dto.email(), dto.password(), RoleBit.READER);

            // Викликаємо твій сервіс (який ми бачили раніше)
            userService.registerNewUser(newUser, dto.password());

            return ResponseEntity.ok(Map.of("message", "Success! Check your email."));

        } catch (RuntimeException e) {
            log.error("API Error: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
