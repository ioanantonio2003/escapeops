package com.antonio.escapeops.service;

import com.antonio.escapeops.dto.CreatePlayerRequest;
import com.antonio.escapeops.dto.PlayerResponse;
import com.antonio.escapeops.entity.Player;
import com.antonio.escapeops.exception.BusinessValidationException;
import com.antonio.escapeops.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Transactional
    public PlayerResponse createPlayer(CreatePlayerRequest request) {
        if (playerRepository.existsByEmail(request.email())) {
            throw new BusinessValidationException("Player email already exists: " + request.email());
        }

        Player player = new Player(
                request.username(),
                request.email(),
                request.phone()
        );

        Player saved = playerRepository.save(player);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PlayerResponse> listPlayers() {
        return playerRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private PlayerResponse toResponse(Player player) {
        return new PlayerResponse(
                player.getId(),
                player.getUsername(),
                player.getEmail(),
                player.getPhone()
        );
    }
}
