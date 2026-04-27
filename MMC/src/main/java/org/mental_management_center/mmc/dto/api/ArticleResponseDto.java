package org.mental_management_center.mmc.dto.api;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ArticleResponseDto(
        UUID id,
        String title,
        String description, // Короткий опис для списку
        String content,     // Повний текст (тільки для авторизованих)
        String authorName,
        LocalDateTime createdAt,
        String thumbnailUrl,
        List<CommentResponseDto> comments // Додаємо дерево коментарів
) {
}
