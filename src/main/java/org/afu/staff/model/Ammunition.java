package org.afu.staff.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ammunition")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ammunition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ammunition_name", nullable = false)
    private String name;

    @Column(name = "caliber", nullable = false)
    private String caliber;
}
