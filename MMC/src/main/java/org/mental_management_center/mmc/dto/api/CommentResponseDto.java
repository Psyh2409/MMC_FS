package org.mental_management_center.mmc.dto.api;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CommentResponseDto(
        UUID id,
        String content,
        String authorName,
        LocalDateTime createdAt,
        List<CommentResponseDto> replies // Рекурсія для відповідей
) {
}
