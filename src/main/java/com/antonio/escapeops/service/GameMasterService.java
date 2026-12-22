package com.antonio.escapeops.service;

import com.antonio.escapeops.dto.CreateGameMasterRequest;
import com.antonio.escapeops.dto.GameMasterResponse;
import com.antonio.escapeops.entity.GameMaster;
import com.antonio.escapeops.exception.BusinessValidationException;
import com.antonio.escapeops.repository.GameMasterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameMasterService {

    private final GameMasterRepository gameMasterRepository;

    public GameMasterService(GameMasterRepository gameMasterRepository) {
        this.gameMasterRepository = gameMasterRepository;
    }

    @Transactional
    public GameMasterResponse createGameMaster(CreateGameMasterRequest request) {
        if (gameMasterRepository.existsByEmail(request.email())) {
            throw new BusinessValidationException("Game master email already exists: " + request.email());
        }

        GameMaster gameMaster = new GameMaster(
                request.fullName(),
                request.email(),
                request.specialization()
        );

        GameMaster saved = gameMasterRepository.save(gameMaster);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<GameMasterResponse> listGameMasters() {
        return gameMasterRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private GameMasterResponse toResponse(GameMaster gameMaster) {
        return new GameMasterResponse(
                gameMaster.getId(),
                gameMaster.getFullName(),
                gameMaster.getEmail(),
                gameMaster.getSpecialization()
        );
    }
}
