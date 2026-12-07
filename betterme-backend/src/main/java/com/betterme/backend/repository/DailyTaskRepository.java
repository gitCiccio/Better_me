package com.betterme.backend.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.betterme.backend.entity.DailyTask;


/**
 * Accesso ai task giornalieri tramite il loro UUID.
 */
public interface DailyTaskRepository extends JpaRepository<DailyTask, UUID> {
    
}
