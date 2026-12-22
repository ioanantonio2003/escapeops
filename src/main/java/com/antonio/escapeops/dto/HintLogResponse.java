package com.antonio.escapeops.dto;

public record HintLogResponse(
        Long id,
        Long bookingSessionId,
        String clueText,
        Integer deliveredAtMinute
) {
}
