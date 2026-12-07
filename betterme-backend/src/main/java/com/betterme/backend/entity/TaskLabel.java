package com.betterme.backend.entity;

import java.util.UUID;

import jakarta.persistence.CheckConstraint;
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
 * Etichetta riutilizzabile di un utente, definita da nome, tipo e colore.
 * Il colore è espresso nel formato esadecimale {@code #RRGGBB}.
 */
@Entity 
@Table(name = "task_label", schema = "public", 
    uniqueConstraints = @UniqueConstraint(
        name = "task_label_id_user_key",
        columnNames = {"id", "user_id"}
    ),
    check = @CheckConstraint (
        name = "task_label_color_check",
        constraint = "color ~* '^#[0-9A-Fa-f]{6}$'"
    )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TaskLabel {
    
    public TaskLabel(String userId, String name, String labelType, String color) {
        this.userId = userId;
        this.name = name;
        this.labelType = labelType;
        this.color = color;
    }
    
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false, length = 255)
    private String userId;

    @Column(name = "name", nullable = false, length = 80)
    @Setter
    private String name;

    @Column(name = "label_type", nullable = false, length = 40)
    @Setter
    private String labelType;

    @Column(name = "color", nullable = false, length = 7)
    @Setter
    private String color;

}
