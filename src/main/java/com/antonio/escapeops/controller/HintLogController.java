package com.antonio.escapeops.controller;

import com.antonio.escapeops.dto.CreateHintLogRequest;
import com.antonio.escapeops.dto.HintLogResponse;
import com.antonio.escapeops.service.HintLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sessions/{sessionId}/hints")
@Tag(name = "Hint Logs", description = "Track hints delivered during live booking sessions")
public class HintLogController {

    private final HintLogService hintLogService;

    public HintLogController(HintLogService hintLogService) {
        this.hintLogService = hintLogService;
    }

    @PostMapping
    @Operation(summary = "Log a hint delivered during a booking session")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Hint logged"),
            @ApiResponse(responseCode = "400", description = "Invalid hint payload"),
            @ApiResponse(responseCode = "404", description = "Booking session not found")
    })
    public ResponseEntity<HintLogResponse> addHint(
            @PathVariable Long sessionId,
            @Valid @RequestBody CreateHintLogRequest request
    ) {
        HintLogResponse created = hintLogService.addHint(sessionId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "List all hints logged for a booking session")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hint logs retrieved"),
            @ApiResponse(responseCode = "404", description = "Booking session not found")
    })
    public ResponseEntity<List<HintLogResponse>> listHintsForSession(@PathVariable Long sessionId) {
        return ResponseEntity.ok(hintLogService.listHintsForSession(sessionId));
    }
}
