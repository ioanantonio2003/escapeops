package com.antonio.escapeops.dto;

import com.antonio.escapeops.entity.Difficulty;

public record EscapeRoomResponse(
        Long id,
        String name,
        String theme,
        Difficulty difficulty,
        Integer maxPlayers,
        Integer durationMinutes,
        boolean active,
        RoomStorylineResponse storyline
) {
}
