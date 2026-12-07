package com.betterme.backend.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.betterme.backend.entity.DailyCheckin;

/**
 * Repository JPA per i check-in giornalieri, identificati da UUID.
 */
public interface DailyCheckinRepository extends JpaRepository<DailyCheckin, UUID> {
    
}
