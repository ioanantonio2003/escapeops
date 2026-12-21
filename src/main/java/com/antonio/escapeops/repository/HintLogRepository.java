package com.antonio.escapeops.repository;

import com.antonio.escapeops.entity.HintLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HintLogRepository extends JpaRepository<HintLog, Long> {

    List<HintLog> findByBookingSessionId(Long bookingSessionId);
}
