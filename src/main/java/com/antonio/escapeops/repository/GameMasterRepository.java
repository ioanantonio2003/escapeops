package com.antonio.escapeops.repository;

import com.antonio.escapeops.entity.GameMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameMasterRepository extends JpaRepository<GameMaster, Long> {

    boolean existsByEmail(String email);
}
