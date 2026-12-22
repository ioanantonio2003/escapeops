package com.antonio.escapeops.controller;

import com.antonio.escapeops.dto.CreateEscapeRoomRequest;
import com.antonio.escapeops.dto.EscapeRoomResponse;
import com.antonio.escapeops.entity.Difficulty;
import com.antonio.escapeops.service.EscapeRoomService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@Tag(name = "Escape Rooms", description = "Manage escape rooms and their storylines")
public class EscapeRoomController {

    private final EscapeRoomService escapeRoomService;

    public EscapeRoomController(EscapeRoomService escapeRoomService) {
        this.escapeRoomService = escapeRoomService;
    }

    @PostMapping
    @Operation(summary = "Create an escape room with its storyline")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Escape room created"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload"),
            @ApiResponse(responseCode = "409", description = "Duplicate escape room name")
    })
    public ResponseEntity<EscapeRoomResponse> createRoom(@Valid @RequestBody CreateEscapeRoomRequest request) {
        EscapeRoomResponse created = escapeRoomService.createRoom(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "List escape rooms with optional difficulty filter")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Escape rooms retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid difficulty query parameter")
    })
    public ResponseEntity<List<EscapeRoomResponse>> listRooms(
            @RequestParam(required = false) Difficulty difficulty
    ) {
        return ResponseEntity.ok(escapeRoomService.listRooms(difficulty));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an escape room by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Escape room found"),
            @ApiResponse(responseCode = "404", description = "Escape room not found")
    })
    public ResponseEntity<EscapeRoomResponse> getRoomById(@PathVariable Long id) {
        return ResponseEntity.ok(escapeRoomService.getRoomById(id));
    }
}
