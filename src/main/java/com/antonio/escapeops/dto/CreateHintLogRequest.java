package com.antonio.escapeops.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateHintLogRequest(
        @NotBlank(message = "Clue text is required")
        @Size(max = 500, message = "Clue text must not exceed 500 characters")
        String clueText,

        @NotNull(message = "Delivery minute is required")
        @Min(value = 1, message = "Delivery minute must be at least 1")
        @Max(value = 180, message = "Delivery minute must not exceed 180")
        Integer deliveredAtMinute
) {
}
