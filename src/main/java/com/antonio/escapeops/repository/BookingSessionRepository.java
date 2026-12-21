package com.antonio.escapeops.repository;

import com.antonio.escapeops.entity.BookingSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingSessionRepository extends JpaRepository<BookingSession, Long> {
}
