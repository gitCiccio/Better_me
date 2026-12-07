package com.betterme.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.betterme.backend.entity.DailyTaskLabel;
import com.betterme.backend.entity.DailyTaskLabelId;

/**
 * Accesso alle assegnazioni di etichette tramite la coppia di UUID del task e dell'etichetta.
 */
public interface DailyTaskLabelRepository extends JpaRepository<DailyTaskLabel, DailyTaskLabelId> {
    
}
