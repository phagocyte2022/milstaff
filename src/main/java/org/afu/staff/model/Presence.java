package org.afu.staff.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "presence")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Presence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "presence_status")
    private String presenceStatus; // "присутній" або "відсутній"

    @Column(name = "absence_reason")
    private String absenceReason; // Причина відсутності, якщо є

    @Column(name = "status_date")
    private LocalDate statusDate; // Дата початку поточного статусу
}