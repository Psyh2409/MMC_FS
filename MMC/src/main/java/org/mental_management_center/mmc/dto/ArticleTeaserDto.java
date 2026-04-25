package org.mental_management_center.mmc.dto;

import java.util.UUID;

public record ArticleTeaserDto(
        UUID id,
        String title,
        String description
) {}
