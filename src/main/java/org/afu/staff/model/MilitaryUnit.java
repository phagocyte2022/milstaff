package org.afu.staff.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

@Entity
@Table(name = "military_unit")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MilitaryUnit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "military_unit_number")
    private String militaryUnitNumber;

    @Column(name = "military_unit_name")
    private String militaryUnitName;
    private String battalion;
    private String platoon;
    private String branch;
}
