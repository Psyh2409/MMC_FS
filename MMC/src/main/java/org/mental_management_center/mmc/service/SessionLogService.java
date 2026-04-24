package org.mental_management_center.mmc.service;

import lombok.RequiredArgsConstructor;
import org.mental_management_center.mmc.web.form.SessionLogForm; // Або SessionLogWebForm, залежно від того, як ти його назвав
import org.mental_management_center.mmc.model.SessionLog;
import org.mental_management_center.mmc.repository.SessionLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SessionLogService {

    private final SessionLogRepository sessionLogRepository;

    // Метод для отримання всіх сесій
    public List<SessionLogForm> getAllSessions() {
        return sessionLogRepository.findAll().stream()
                .map(this::convertToWebForm)
                .collect(Collectors.toList());
    }

    // ВНУТРІШНЯ ЛОГІКА ПЕРЕТВОРЕННЯ
    private SessionLogForm convertToWebForm(SessionLog log) {
        SessionLogForm form = new SessionLogForm();

        // Встановлюємо ID
        form.setId(log.getId());

        // ВИПРАВЛЕНО: Використовуємо getName() з твого класу User
        if (log.getClient() != null) {
            form.setClientFullName(log.getClient().getName());
        }
        if (log.getTherapist() != null) {
            form.setTherapistFullName(log.getTherapist().getName());
        }

        form.setCreatedAt(log.getCreatedAt());
        form.setNotes(log.getNotes());
        form.setSessionType(log.getSessionType());

        return form;
    }
}