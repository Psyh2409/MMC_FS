package org.mental_management_center.mmc.controller.api;

import lombok.RequiredArgsConstructor;
import org.mental_management_center.mmc.dto.SessionLogDto;
import org.mental_management_center.mmc.service.SessionLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions") // Шлях, за яким Angular буде шукати журнал
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200") // Дозволяємо Angular (порт 4200) звертатися до Java
public class SessionLogController {

    private final SessionLogService sessionLogService;

    // GET запит: http://localhost:8080/api/v1/sessions
    @GetMapping
    public List<SessionLogDto> getJournal() {
        return sessionLogService.getAllSessions();
    }
}