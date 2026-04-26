package org.mental_management_center.mmc.controller.api;

import lombok.RequiredArgsConstructor;
import org.mental_management_center.mmc.dto.api.ArticleTeaserDto;
import org.mental_management_center.mmc.service.ArticleService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/articles") // Нова адреса для Angular
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ArticleApiController {

    private final ArticleService articleService;

    @GetMapping("/teasers")
    public List<ArticleTeaserDto> getTeasers() {
        // Ми використовуємо твій ІСНУЮЧИЙ сервіс!
        // Просто перетворюємо результат у легкі DTO
        return articleService.findAll().stream()
                .map(article -> new ArticleTeaserDto(
                        article.getId(),
                        article.getTitle(),
                        article.getDescription()
                ))
                .collect(Collectors.toList());
    }
}