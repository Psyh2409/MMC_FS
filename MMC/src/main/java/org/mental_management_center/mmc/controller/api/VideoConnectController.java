package org.mental_management_center.mmc.controller.api;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/video")
@CrossOrigin(origins = "http://localhost:4200") // Дозволяємо Ангуляру доступ
public class VideoConnectController {

    @GetMapping("/status")
    public Map<String, String> getVideoStatus() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "ALIVE");
        response.put("message", "Бекенд MMC: Перевірка №2 успішна!");
        return response;
    }
}