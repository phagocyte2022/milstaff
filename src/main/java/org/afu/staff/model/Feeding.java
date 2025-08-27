package org.afu.staff.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "feeding")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Feeding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "report_date")
    private LocalDate reportDate;

    @Column(name = "report_action")
    private String reportAction; // "зарахування" або "зняття"

    @Column(name = "feeding_status_date")
    private LocalDate feedingStatusDate; // Дата початку дії статусу

    @Column(name = "feeding_status")
    private String feedingStatus; // "зараховано" або "знято"

    @Column(name = "non_feeding_reason")
    private String nonFeedingReason; // Причина відсутності
}