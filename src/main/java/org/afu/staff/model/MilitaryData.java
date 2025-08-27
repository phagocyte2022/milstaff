package org.afu.staff.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "military_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MilitaryData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rank;
    private String position;

    @Column(name = "date_of_mobilization")
    private LocalDate dateOfMobilization;

    private boolean contractSigned; // true - контрактник, false - мобілізований
}