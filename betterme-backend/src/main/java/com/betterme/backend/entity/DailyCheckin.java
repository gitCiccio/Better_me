package com.betterme.backend.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Rilevazione giornaliera dell'umore di un utente.
 * Il database ammette un solo check-in per utente e data, con un valore da 1 a 5.
 */
@Entity 
@Table(name = "daily_checkin", schema = "public")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DailyCheckin {

    public DailyCheckin(String userId, LocalDate checkinDate, short mood) {
        this.userId = userId;
        this.checkinDate = checkinDate;
        this.mood = mood;
    }

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false, length = 255)
    private String userId;

    @Column(name = "checkin_date", nullable = false)
    private LocalDate checkinDate;

    @Column(name = "mood", nullable = false)
    private short mood;
}
