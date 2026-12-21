package com.antonio.escapeops.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "hint_logs")
public class HintLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "clue_text", nullable = false, length = 500)
    private String clueText;

    @Column(name = "delivered_at_minute", nullable = false)
    private Integer deliveredAtMinute;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_session_id", nullable = false)
    private BookingSession bookingSession;

    public HintLog() {
    }

    public HintLog(String clueText, Integer deliveredAtMinute, BookingSession bookingSession) {
        this.clueText = clueText;
        this.deliveredAtMinute = deliveredAtMinute;
        this.bookingSession = bookingSession;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClueText() {
        return clueText;
    }

    public void setClueText(String clueText) {
        this.clueText = clueText;
    }

    public Integer getDeliveredAtMinute() {
        return deliveredAtMinute;
    }

    public void setDeliveredAtMinute(Integer deliveredAtMinute) {
        this.deliveredAtMinute = deliveredAtMinute;
    }

    public BookingSession getBookingSession() {
        return bookingSession;
    }

    public void setBookingSession(BookingSession bookingSession) {
        this.bookingSession = bookingSession;
    }
}
