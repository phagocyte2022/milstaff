package org.afu.staff.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "unit_weapon")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnitWeapon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "weapon_name", nullable = false)
    private String weaponName;

    @Column(name = "caliber", nullable = false)
    private String caliber;

    @Column(name = "serial_number", nullable = false, unique = true)
    private String serialNumber;

    @ManyToOne
    @JoinColumn(name = "military_unit_id", nullable = false)
    private MilitaryUnit militaryUnit;
}
