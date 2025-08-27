package org.afu.staff.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventType; // Тип події (зміна прізвища, звання, тощо)

    @Column(name = "related_personnel_id")
    private Long relatedPersonnelId; // ID особи, до якої стосується подія

    private String previousValue; // Попереднє значення поля
    private String newValue; // Нове значення поля

    @Column(name = "changed_by")
    private String changedBy; // Користувач, який вніс зміну

    @Column(name = "change_date")
    private LocalDateTime changeDate; // Дата та час зміни

    @Column(name = "rollback_reason")
    private String rollbackReason; // Причина відкату (якщо застосовується)
}