package org.mental_management_center.mmc.dto.api;

import java.util.UUID;

public record ArticleTeaserDto(
        UUID id,
        String title,
        String description
) {}
