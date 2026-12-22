package com.antonio.escapeops.dto;

import com.antonio.escapeops.entity.SessionStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateSessionStatusRequest(
        @NotNull(message = "Session status is required")
        SessionStatus status
) {
}
