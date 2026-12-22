package com.antonio.escapeops.dto;

import com.antonio.escapeops.entity.Difficulty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateEscapeRoomRequest(
        @NotBlank(message = "Room name is required")
        @Size(max = 100, message = "Room name must not exceed 100 characters")
        String name,

        @NotBlank(message = "Theme is required")
        @Size(max = 100, message = "Theme must not exceed 100 characters")
        String theme,

        @NotNull(message = "Difficulty is required")
        Difficulty difficulty,

        @NotNull(message = "Max players is required")
        @Min(value = 1, message = "Max players must be at least 1")
        @Max(value = 20, message = "Max players must not exceed 20")
        Integer maxPlayers,

        @NotNull(message = "Duration is required")
        @Min(value = 15, message = "Duration must be at least 15 minutes")
        @Max(value = 180, message = "Duration must not exceed 180 minutes")
        Integer durationMinutes,

        @NotNull(message = "Active status is required")
        Boolean active,

        @NotNull(message = "Storyline is required")
        @Valid
        RoomStorylineRequest storyline
) {
}
