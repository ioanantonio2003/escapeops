package com.antonio.escapeops.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

public record CreateBookingSessionRequest(
        @NotBlank(message = "Team name is required")
        @Size(max = 100, message = "Team name must not exceed 100 characters")
        String teamName,

        @NotNull(message = "Scheduled time is required")
        @Future(message = "Scheduled time must be in the future")
        LocalDateTime scheduledAt,

        @NotNull(message = "Escape room ID is required")
        Long escapeRoomId,

        @NotNull(message = "Game master ID is required")
        Long gameMasterId,

        @NotNull(message = "Player IDs are required")
        @Size(min = 1, message = "At least one player is required")
        List<@NotNull(message = "Player ID must not be null") Long> playerIds
) {
}
