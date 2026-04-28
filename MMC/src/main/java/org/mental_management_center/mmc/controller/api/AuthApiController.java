package org.mental_management_center.mmc.controller.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.mental_management_center.mmc.dto.api.RegisterRequestDto;
import org.mental_management_center.mmc.model.RoleBit;
import org.mental_management_center.mmc.model.User;
import org.mental_management_center.mmc.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApiController {

    // Твій ручний логер (я ПРИБРАВ @Slf4j зверху, щоб не було конфлікту)
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AuthApiController.class);

    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData,
                                   HttpServletRequest request,
                                   HttpServletResponse response) {
        String email = loginData.get("email");
        String password = loginData.get("password");

        log.info("=== ДІАГНОСТИКА: ПЕРЕВІРКА ПАРОЛЯ ===");

        // 1. Перевіряємо HEX (байти) пароля, щоб побачити невидимі символи
        if (password != null) {
            StringBuilder hex = new StringBuilder();
            for (byte b : password.getBytes()) {
                hex.append(String.format("%02X ", b));
            }
            log.info("Пароль у HEX: [{}]", hex.toString().trim());
        }

        // 2. Перевіряємо, який саме об'єкт енкодера нам підсунув Spring
        log.info("ID Енкодера в API: {}", System.identityHashCode(passwordEncoder));
        log.info("Клас енкодера: {}", passwordEncoder.getClass().getName());

        return userService.findByEmail(email)
                .map(user -> {
                    // 3. Перевіряємо сам хеш у базі
                    log.info("Хеш у базі починається на: {}", user.getPassword().substring(0, 10));

                    boolean isMatch = passwordEncoder.matches(password, user.getPassword());

                    if (!isMatch) {
                        log.error("BCrypt ВІДМОВА: Пароль не збігається з хешем!");
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid password"));
                    }

                    // Якщо пароль підійшов — створюємо сесію (ПРАВИЛЬНО!)
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            user, null, user.getAuthorities());
                    SecurityContext context = SecurityContextHolder.createEmptyContext();
                    context.setAuthentication(auth);
                    SecurityContextHolder.setContext(context);
                    securityContextRepository.saveContext(context, request, response);

                    log.info("УСПІХ: Адмін увійшов!");
                    return ResponseEntity.ok(Map.of("userName", user.getName(), "status", "Success"));
                })
                .orElseGet(() -> {
                    log.warn("Користувача не знайдено");
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "User not found"));
                });
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDto dto) {
        log.info("API: Спроба реєстрації для {}", dto.email());
        try {
            User newUser = new User(dto.name(), dto.email(), dto.password(), RoleBit.READER);
            userService.registerNewUser(newUser, dto.password());
            return ResponseEntity.ok(Map.of("message", "Success! Check email"));
        } catch (RuntimeException e) {
            log.error("API Error: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/user-status")
    public ResponseEntity<?> getUserStatus() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("status", "Anonymous"));
        }
        return ResponseEntity.ok(Map.of("status", "Authenticated", "email", auth.getName()));
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        // Тепер це не впаде, бо в сесії лежить об'єкт User, а не String
        if (authentication == null || !authentication.isAuthenticated() || !(authentication.getPrincipal() instanceof User)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(Map.of(
                "name", user.getName(),
                "role", user.getPrimaryRoleName()
        ));
    }


    // 2. Метод для виходу (Logout)
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            new org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler()
                    .logout(request, response, auth);
        }
        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }
}