package com.antonio.escapeops.service;

import com.antonio.escapeops.dto.BookingSessionResponse;
import com.antonio.escapeops.dto.CreateBookingSessionRequest;
import com.antonio.escapeops.dto.PlayerResponse;
import com.antonio.escapeops.dto.UpdateSessionStatusRequest;
import com.antonio.escapeops.entity.BookingSession;
import com.antonio.escapeops.entity.EscapeRoom;
import com.antonio.escapeops.entity.GameMaster;
import com.antonio.escapeops.entity.Player;
import com.antonio.escapeops.entity.SessionStatus;
import com.antonio.escapeops.exception.BusinessValidationException;
import com.antonio.escapeops.exception.ResourceNotFoundException;
import com.antonio.escapeops.repository.BookingSessionRepository;
import com.antonio.escapeops.repository.EscapeRoomRepository;
import com.antonio.escapeops.repository.GameMasterRepository;
import com.antonio.escapeops.repository.PlayerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookingSessionService {

    private final BookingSessionRepository bookingSessionRepository;
    private final EscapeRoomRepository escapeRoomRepository;
    private final GameMasterRepository gameMasterRepository;
    private final PlayerRepository playerRepository;

    public BookingSessionService(
            BookingSessionRepository bookingSessionRepository,
            EscapeRoomRepository escapeRoomRepository,
            GameMasterRepository gameMasterRepository,
            PlayerRepository playerRepository
    ) {
        this.bookingSessionRepository = bookingSessionRepository;
        this.escapeRoomRepository = escapeRoomRepository;
        this.gameMasterRepository = gameMasterRepository;
        this.playerRepository = playerRepository;
    }

    @Transactional
    public BookingSessionResponse createBooking(CreateBookingSessionRequest request) {
        EscapeRoom room = escapeRoomRepository.findById(request.escapeRoomId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Escape room not found with id: " + request.escapeRoomId()));

        GameMaster gameMaster = gameMasterRepository.findById(request.gameMasterId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Game master not found with id: " + request.gameMasterId()));

        Set<Long> uniquePlayerIds = new LinkedHashSet<>(request.playerIds());
        if (uniquePlayerIds.size() > room.getMaxPlayers()) {
            throw new BusinessValidationException(
                    "Player count (" + uniquePlayerIds.size() + ") exceeds room max capacity (" + room.getMaxPlayers() + ")",
                    HttpStatus.BAD_REQUEST
            );
        }

        List<Player> foundPlayers = playerRepository.findAllById(uniquePlayerIds);
        if (foundPlayers.size() != uniquePlayerIds.size()) {
            throw new ResourceNotFoundException("One or more players were not found for the provided IDs");
        }

        BookingSession session = new BookingSession(
                request.teamName(),
                request.scheduledAt(),
                SessionStatus.SCHEDULED,
                room,
                gameMaster,
                new LinkedHashSet<>(foundPlayers)
        );

        BookingSession saved = bookingSessionRepository.save(session);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<BookingSessionResponse> listSessions() {
        return bookingSessionRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public BookingSessionResponse updateSessionStatus(Long sessionId, UpdateSessionStatusRequest request) {
        BookingSession session = bookingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking session not found with id: " + sessionId));

        session.setStatus(request.status());
        BookingSession updated = bookingSessionRepository.save(session);
        return toResponse(updated);
    }

    private BookingSessionResponse toResponse(BookingSession session) {
        List<PlayerResponse> players = session.getPlayers().stream()
                .map(player -> new PlayerResponse(
                        player.getId(),
                        player.getUsername(),
                        player.getEmail(),
                        player.getPhone()
                ))
                .toList();

        return new BookingSessionResponse(
                session.getId(),
                session.getTeamName(),
                session.getScheduledAt(),
                session.getStatus(),
                session.getEscapeRoom().getId(),
                session.getEscapeRoom().getName(),
                session.getGameMaster().getId(),
                session.getGameMaster().getFullName(),
                players
        );
    }
}
