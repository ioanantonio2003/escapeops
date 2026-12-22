package com.antonio.escapeops.dto;

public record GameMasterResponse(
        Long id,
        String fullName,
        String email,
        String specialization
) {
}
