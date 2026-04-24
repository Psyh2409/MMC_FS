package org.mental_management_center.mmc.web.form;

import lombok.Data;
import org.mental_management_center.mmc.model.SessionType;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class SessionLogForm {

    private UUID id;

    // ЗВЕРНИ УВАГУ: Ми не передаємо сюди об'єкт User.
    // Ми передаємо лише імена, щоб Angular міг їх просто намалювати в таблиці.
    private String clientFullName;
    private String therapistFullName;

    private LocalDateTime createdAt;
    private String notes;
    private SessionType sessionType;
}
