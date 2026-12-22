package com.antonio.escapeops.service;

import com.antonio.escapeops.dto.CreateHintLogRequest;
import com.antonio.escapeops.dto.HintLogResponse;
import com.antonio.escapeops.entity.BookingSession;
import com.antonio.escapeops.entity.HintLog;
import com.antonio.escapeops.exception.ResourceNotFoundException;
import com.antonio.escapeops.repository.BookingSessionRepository;
import com.antonio.escapeops.repository.HintLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HintLogService {

    private final HintLogRepository hintLogRepository;
    private final BookingSessionRepository bookingSessionRepository;

    public HintLogService(
            HintLogRepository hintLogRepository,
            BookingSessionRepository bookingSessionRepository
    ) {
        this.hintLogRepository = hintLogRepository;
        this.bookingSessionRepository = bookingSessionRepository;
    }

    @Transactional
    public HintLogResponse addHint(Long sessionId, CreateHintLogRequest request) {
        BookingSession session = bookingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking session not found with id: " + sessionId));

        HintLog hintLog = new HintLog(
                request.clueText(),
                request.deliveredAtMinute(),
                session
        );

        HintLog saved = hintLogRepository.save(hintLog);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<HintLogResponse> listHintsForSession(Long sessionId) {
        if (!bookingSessionRepository.existsById(sessionId)) {
            throw new ResourceNotFoundException("Booking session not found with id: " + sessionId);
        }

        return hintLogRepository.findByBookingSessionId(sessionId).stream()
                .map(this::toResponse)
                .toList();
    }

    private HintLogResponse toResponse(HintLog hintLog) {
        return new HintLogResponse(
                hintLog.getId(),
                hintLog.getBookingSession().getId(),
                hintLog.getClueText(),
                hintLog.getDeliveredAtMinute()
        );
    }
}
