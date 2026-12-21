package com.antonio.escapeops.repository;

import com.antonio.escapeops.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {

    boolean existsByEmail(String email);
}
