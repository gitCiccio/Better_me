package com.betterme.backend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.betterme.backend.entity.TaskLabel;

/**
 * Accesso alle etichette riutilizzabili tramite il loro UUID.
 */
public interface TaskLabelRepository extends JpaRepository<TaskLabel, UUID> {
    
}
