package org.mental_management_center.mmc.dto.api;

public record RegisterRequestDto(
        String name,     // Додали ім'я!
        String email,
        String password) {
}
