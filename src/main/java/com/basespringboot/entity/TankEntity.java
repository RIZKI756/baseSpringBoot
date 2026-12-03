package com.basespringboot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tanks")
public class TankEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer tier;

    @Column(nullable = false)
    private String type;

    private Integer baseHp;
    private Integer baseArmor;
    private Integer baseViewRange;
    private Integer baseSpeed;

    @Getter 
    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nation_id", nullable = false)
    private NationEntity nation;

}