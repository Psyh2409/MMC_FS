package org.mental_management_center.mmc.controller.api;

import lombok.RequiredArgsConstructor;
import org.mental_management_center.mmc.dto.api.ArticleResponseDto;
import org.mental_management_center.mmc.dto.api.ArticleTeaserDto;
import org.mental_management_center.mmc.dto.api.CommentResponseDto;
import org.mental_management_center.mmc.model.Article;
import org.mental_management_center.mmc.model.Comment;
import org.mental_management_center.mmc.repository.CommentRepository;
import org.mental_management_center.mmc.service.ArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/articles")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class ArticleApiController {

    private final ArticleService articleService;
    private final CommentRepository commentRepository;

    @GetMapping("/teasers")
    public List<ArticleTeaserDto> getTeasers() {
        return articleService.findAll().stream()
                .map(article -> new ArticleTeaserDto(
                        article.getId(),
                        article.getTitle(),
                        article.getDescription()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponseDto> getArticle(@PathVariable UUID id) {
        Article article = articleService.findById(id);

        // ВИПРАВЛЕНО: Використовуємо репозиторій, щоб дістати дерево коментарів для статті
        // Твій метод findCommentsWithTreeByArticle сам фільтрує кореневі (parent IS NULL)
        List<Comment> rootComments = commentRepository.findCommentsWithTreeByArticle(article);

        List<CommentResponseDto> commentDtos = rootComments.stream()
                .map(this::mapToCommentDto)
                .collect(Collectors.toList());

        // Згідно з твоїм Record ArticleResponseDto, додаємо thumbnailUrl (поки null)
        ArticleResponseDto response = new ArticleResponseDto(
                article.getId(),
                article.getTitle(),
                article.getDescription(),
                article.getContent(),
                article.getAuthor().getName(),
                article.getPublishedAt(),
                null, // thumbnailUrl
                commentDtos
        );

        return ResponseEntity.ok(response);
    }

    private CommentResponseDto mapToCommentDto(Comment comment) {
        // Перевірка на null для replies, щоб уникнути помилок при рекурсії
        List<CommentResponseDto> replies = (comment.getReplies() != null)
                ? comment.getReplies().stream()
                .map(this::mapToCommentDto)
                .collect(Collectors.toList())
                : Collections.emptyList();

        return new CommentResponseDto(
                comment.getId(),
                comment.getContent(),
                comment.getAuthor().getName(),
                comment.getCreatedAt(),
                replies
        );
    }

    @GetMapping("/{id}/teaser")
    public ResponseEntity<ArticleTeaserDto> getSingleTeaser(@PathVariable UUID id) {
        return articleService.findByIdOptional(id)
                .map(article -> new ArticleTeaserDto(
                        article.getId(),
                        article.getTitle(),
                        article.getDescription()
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}/teasers")
    public List<ArticleTeaserDto> getTeasersByCategory(@PathVariable String category) {
        return articleService.findByCategory(category).stream()
                .map(article -> new ArticleTeaserDto(
                        article.getId(),
                        article.getTitle(),
                        article.getDescription()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/categories")
    public ResponseEntity<Map<String, String>> getCategories() {
        Map<String, String> categories = articleService.getAllCategoryTranslations();

        if (categories.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "inner-calm", "Тривога та панічні стани",
                    "restore-resource", "Відновлення ресурсу"
            ));
        }
        return ResponseEntity.ok(categories);
    }
}