package com.antonio.escapeops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoomStorylineRequest(
        @NotBlank(message = "Synopsis is required")
        @Size(max = 1000, message = "Synopsis must not exceed 1000 characters")
        String synopsis,

        @NotBlank(message = "Lore author is required")
        @Size(max = 100, message = "Lore author must not exceed 100 characters")
        String loreAuthor,

        @NotBlank(message = "Age rating is required")
        @Size(max = 20, message = "Age rating must not exceed 20 characters")
        String ageRating
) {
}
