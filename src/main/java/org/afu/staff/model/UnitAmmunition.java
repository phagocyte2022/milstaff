package org.afu.staff.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "unit_ammunition")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnitAmmunition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ammunition_id", nullable = false)
    private Ammunition ammunition;

    @ManyToOne
    @JoinColumn(name = "military_unit_id", nullable = false)
    private MilitaryUnit militaryUnit;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "last_updated", nullable = false)
    private LocalDate lastUpdated;
}
