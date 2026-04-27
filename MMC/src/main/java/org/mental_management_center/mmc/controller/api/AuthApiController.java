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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthApiController {

    // Твій ручний логер (я ПРИБРАВ @Slf4j зверху, щоб не було конфлікту)
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AuthApiController.class);

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData,
                                   HttpServletRequest request,
                                   HttpServletResponse response) {
        String email = loginData.get("email");
        String password = loginData.get("password");

        log.info("API: Спроба входу для {}", email);

        return userService.findByEmail(email)
                .map(user -> {
                    if (!passwordEncoder.matches(password, user.getPassword())) {
                        log.warn("Невдала спроба: невірний пароль для {}", email);
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Невірний пароль"));
                    }

                    if (!user.isEnabled()) {
                        log.warn("Невдала спроба: акаунт {} не активовано", email);
                        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", "Акаунт не активовано"));
                    }

                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            user.getEmail(), null, user.getAuthorities());

                    SecurityContext context = SecurityContextHolder.createEmptyContext();
                    context.setAuthentication(auth);
                    SecurityContextHolder.setContext(context);

                    securityContextRepository.saveContext(context, request, response);

                    log.info("API: Користувач {} авторизований успішно", email);

                    return ResponseEntity.ok(Map.of("userName", user.getName(), "message", "Success"));
                })
                .orElseGet(() -> {
                    log.warn("Невдала спроба: користувача {} не знайдено", email);
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Невірний email"));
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
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        // authentication.getName() зазвичай повертає email (логін).
        // Витягуємо юзера з бази, щоб віддати його гарне ім'я для хедера.
        return userService.findByEmail(authentication.getName())
                .map(user -> ResponseEntity.ok(Map.of("name", user.getName())))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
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