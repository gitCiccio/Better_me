package com.betterme.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Assegnazione di un'etichetta a un'attività.
 * Le chiavi esterne verificano che attività ed etichetta abbiano lo stesso proprietario.
 */
@Entity
@Table(name = "daily_task_label", schema = "public")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DailyTaskLabel {

    public DailyTaskLabel(DailyTaskLabelId id, String userId) {
        this.id = id;
        this.userId = userId;
    }
    
    @EmbeddedId 
    private DailyTaskLabelId id;

    @Column (name = "user_id", nullable = false, length = 255)
    private String userId;
}
