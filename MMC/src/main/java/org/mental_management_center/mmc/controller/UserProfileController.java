package org.mental_management_center.mmc.controller;

import org.mental_management_center.mmc.dto.PasswordChangeDto;
import org.mental_management_center.mmc.dto.ProfileUpdateDto;
import org.mental_management_center.mmc.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.security.Principal;

@Controller
public class UserProfileController {

    private final UserService userService;

    public UserProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public String showProfile(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        userService.findByEmail(principal.getName()).ifPresent(user -> {
            model.addAttribute("user", user);
            if (!model.containsAttribute("profileUpdateDto")) {
                ProfileUpdateDto profileUpdateDto = new ProfileUpdateDto();
                profileUpdateDto.setName(user.getName());
                model.addAttribute("profileUpdateDto", profileUpdateDto);
            }
        });
        if (!model.containsAttribute("passwordChangeDto")) {
            model.addAttribute("passwordChangeDto", new PasswordChangeDto());
        }

        return "profile";
    }

    @PostMapping("/profile/password")
    public String changePassword(@Valid @ModelAttribute("passwordChangeDto") PasswordChangeDto passwordChangeDto,
                                 BindingResult result,
                                 Principal principal,
                                 Model model) {
        if (principal == null) {
            return "redirect:/login";
        }

        userService.findByEmail(principal.getName()).ifPresent(user -> model.addAttribute("user", user));

        if (result.hasErrors()) {
            return "profile";
        }

        try {
            userService.changePassword(
                    principal.getName(),
                    passwordChangeDto.getCurrentPassword(),
                    passwordChangeDto.getNewPassword(),
                    passwordChangeDto.getConfirmNewPassword()
            );
            model.addAttribute("passwordSuccess", "Пароль успішно змінено.");
            model.addAttribute("passwordChangeDto", new PasswordChangeDto());
            return "profile";
        } catch (RuntimeException e) {
            model.addAttribute("passwordError", e.getMessage());
            return "profile";
        }
    }

    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("profileUpdateDto") ProfileUpdateDto profileUpdateDto,
                                BindingResult result,
                                Principal principal,
                                Model model) {
        if (principal == null) {
            return "redirect:/login";
        }

        userService.findByEmail(principal.getName()).ifPresent(user -> model.addAttribute("user", user));
        if (!model.containsAttribute("passwordChangeDto")) {
            model.addAttribute("passwordChangeDto", new PasswordChangeDto());
        }

        if (result.hasErrors()) {
            return "profile";
        }

        try {
            userService.updateProfileName(principal.getName(), profileUpdateDto.getName());
            userService.findByEmail(principal.getName()).ifPresent(user -> {
                model.addAttribute("user", user);
                ProfileUpdateDto refreshedDto = new ProfileUpdateDto();
                refreshedDto.setName(user.getName());
                model.addAttribute("profileUpdateDto", refreshedDto);
            });
            model.addAttribute("profileSuccess", "Профіль успішно оновлено.");
            return "profile";
        } catch (RuntimeException e) {
            model.addAttribute("profileError", e.getMessage());
            return "profile";
        }
    }
}
