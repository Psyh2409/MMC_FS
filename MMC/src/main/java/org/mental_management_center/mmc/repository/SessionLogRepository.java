package org.mental_management_center.mmc.repository; // Перевір свій шлях

import org.mental_management_center.mmc.model.SessionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

// @Repository каже Спрінгу, що цей файл відповідає за спілкування з базою даних
@Repository
public interface SessionLogRepository extends JpaRepository<SessionLog, UUID> {

    // Тобі навіть не треба нічого тут писати!
    // JpaRepository вже має всі базові методи.
    // Але якщо в майбутньому ти захочеш знайти всі сесії конкретного клієнта,
    // ти просто допишеш тут один рядок:
    // List<SessionLog> findAllByClientId(UUID clientId);
}