package com.betterme.backend.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Chiave composta dell'assegnazione, formata dagli UUID dell'attività e dell'etichetta.
 */
@Embeddable 
@Getter
@EqualsAndHashCode
public class DailyTaskLabelId {

    protected DailyTaskLabelId() {}

    public DailyTaskLabelId(UUID taskId, UUID labelId) {
        this.taskId = taskId;
        this.labelId = labelId;
    }

    @Column(name = "task_id", nullable = false)
    private UUID taskId;

    @Column(name = "label_id", nullable = false)
    private UUID labelId;
}
