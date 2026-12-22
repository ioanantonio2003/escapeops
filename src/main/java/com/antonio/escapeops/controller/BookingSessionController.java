package com.antonio.escapeops.controller;

import com.antonio.escapeops.dto.BookingSessionResponse;
import com.antonio.escapeops.dto.CreateBookingSessionRequest;
import com.antonio.escapeops.dto.UpdateSessionStatusRequest;
import com.antonio.escapeops.service.BookingSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@Tag(name = "Booking Sessions", description = "Schedule and manage team booking sessions")
public class BookingSessionController {

    private final BookingSessionService bookingSessionService;

    public BookingSessionController(BookingSessionService bookingSessionService) {
        this.bookingSessionService = bookingSessionService;
    }

    @PostMapping
    @Operation(summary = "Create a new booking session")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Booking session created"),
            @ApiResponse(responseCode = "400", description = "Invalid payload or room capacity exceeded"),
            @ApiResponse(responseCode = "404", description = "Referenced room, game master, or player not found")
    })
    public ResponseEntity<BookingSessionResponse> createBooking(
            @Valid @RequestBody CreateBookingSessionRequest request
    ) {
        BookingSessionResponse created = bookingSessionService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "List all booking sessions")
    @ApiResponse(responseCode = "200", description = "Booking sessions retrieved")
    public ResponseEntity<List<BookingSessionResponse>> listSessions() {
        return ResponseEntity.ok(bookingSessionService.listSessions());
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update the status of a booking session")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Booking session status updated"),
            @ApiResponse(responseCode = "400", description = "Invalid status payload"),
            @ApiResponse(responseCode = "404", description = "Booking session not found")
    })
    public ResponseEntity<BookingSessionResponse> updateSessionStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateSessionStatusRequest request
    ) {
        return ResponseEntity.ok(bookingSessionService.updateSessionStatus(id, request));
    }
}
