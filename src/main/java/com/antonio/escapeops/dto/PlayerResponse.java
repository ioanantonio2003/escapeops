package com.antonio.escapeops.dto;

public record PlayerResponse(
        Long id,
        String username,
        String email,
        String phone
) {
}
