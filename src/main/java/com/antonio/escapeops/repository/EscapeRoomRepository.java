package com.antonio.escapeops.repository;

import com.antonio.escapeops.entity.Difficulty;
import com.antonio.escapeops.entity.EscapeRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EscapeRoomRepository extends JpaRepository<EscapeRoom, Long> {

    List<EscapeRoom> findByDifficulty(Difficulty difficulty);
}
