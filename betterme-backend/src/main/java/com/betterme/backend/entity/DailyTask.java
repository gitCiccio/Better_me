package com.betterme.backend.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Attività pianificata da un utente per un giorno specifico.
 * Un'attività appena creata parte come non completata.
 */
@Entity
@Table(name = "daily_task", schema = "public",
    uniqueConstraints = @UniqueConstraint(
        name = "daily_task_id_user_key",
        columnNames = {"id", "user_id"}
    )
)
@Getter 
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DailyTask {
    
    public DailyTask(String userId, LocalDate taskDate, String title) {
        this.userId = userId;
        this.taskDate = taskDate;
        this.title = title;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column (name = "user_id", nullable = false,  length = 255)
    private String userId;

    @Column (name = "task_date", nullable = false)
    private LocalDate taskDate;

    @Column (name = "title", nullable = false, length = 255)
    @Setter
    private String title;

    @Column(name = "completed", nullable = false)
    @Setter 
    private boolean completed;
}
