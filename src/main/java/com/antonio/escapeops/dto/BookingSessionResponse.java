package com.antonio.escapeops.dto;

import com.antonio.escapeops.entity.SessionStatus;

import java.time.LocalDateTime;
import java.util.List;

public record BookingSessionResponse(
        Long id,
        String teamName,
        LocalDateTime scheduledAt,
        SessionStatus status,
        Long escapeRoomId,
        String escapeRoomName,
        Long gameMasterId,
        String gameMasterName,
        List<PlayerResponse> players
) {
}
