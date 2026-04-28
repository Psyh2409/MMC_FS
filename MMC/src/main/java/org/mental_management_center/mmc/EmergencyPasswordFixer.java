package org.mental_management_center.mmc;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.mental_management_center.mmc.repository.UserRepository; // Перевір імпорт!

@Component
public class EmergencyPasswordFixer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public EmergencyPasswordFixer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void fixAdminPassword() {
        userRepository.findByEmail("mental.m.center@gmail.com").ifPresent(user -> {
            // Твій власний енкодер створює справжній, правильний хеш
            user.setPassword(passwordEncoder.encode("AdminMMC"));
            userRepository.save(user);
            System.out.println("====== ПАРОЛЬ АДМІНА УСПІШНО ОНОВЛЕНО НА AdminMMC ЧЕРЕЗ SPRING ======");
        });
    }
}