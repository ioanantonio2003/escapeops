package com.antonio.escapeops.service;

import com.antonio.escapeops.dto.CreateEscapeRoomRequest;
import com.antonio.escapeops.dto.EscapeRoomResponse;
import com.antonio.escapeops.dto.RoomStorylineResponse;
import com.antonio.escapeops.entity.Difficulty;
import com.antonio.escapeops.entity.EscapeRoom;
import com.antonio.escapeops.entity.RoomStoryline;
import com.antonio.escapeops.exception.ResourceNotFoundException;
import com.antonio.escapeops.repository.EscapeRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EscapeRoomService {

    private final EscapeRoomRepository escapeRoomRepository;

    public EscapeRoomService(EscapeRoomRepository escapeRoomRepository) {
        this.escapeRoomRepository = escapeRoomRepository;
    }

    @Transactional
    public EscapeRoomResponse createRoom(CreateEscapeRoomRequest request) {
        RoomStoryline storyline = new RoomStoryline(
                request.storyline().synopsis(),
                request.storyline().loreAuthor(),
                request.storyline().ageRating()
        );

        EscapeRoom room = new EscapeRoom(
                request.name(),
                request.theme(),
                request.difficulty(),
                request.maxPlayers(),
                request.durationMinutes(),
                Boolean.TRUE.equals(request.active()),
                storyline
        );

        EscapeRoom saved = escapeRoomRepository.save(room);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<EscapeRoomResponse> listRooms(Difficulty difficulty) {
        List<EscapeRoom> rooms = difficulty != null
                ? escapeRoomRepository.findByDifficulty(difficulty)
                : escapeRoomRepository.findAll();

        return rooms.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EscapeRoomResponse getRoomById(Long id) {
        EscapeRoom room = escapeRoomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Escape room not found with id: " + id));
        return toResponse(room);
    }

    private EscapeRoomResponse toResponse(EscapeRoom room) {
        RoomStoryline storyline = room.getStoryline();
        RoomStorylineResponse storylineResponse = new RoomStorylineResponse(
                storyline.getId(),
                storyline.getSynopsis(),
                storyline.getLoreAuthor(),
                storyline.getAgeRating()
        );
        return new EscapeRoomResponse(
                room.getId(),
                room.getName(),
                room.getTheme(),
                room.getDifficulty(),
                room.getMaxPlayers(),
                room.getDurationMinutes(),
                room.isActive(),
                storylineResponse
        );
    }
}
