package com.basespringboot.entity;

import jakarta.persistence.*;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nation_id", nullable = false)
    private NationEntity nation;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTier() {
        return tier;
    }

    public void setTier(Integer tier) {
        this.tier = tier;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getBaseHp() {
        return baseHp;
    }

    public void setBaseHp(Integer baseHp) {
        this.baseHp = baseHp;
    }

    public Integer getBaseArmor() {
        return baseArmor;
    }

    public void setBaseArmor(Integer baseArmor) {
        this.baseArmor = baseArmor;
    }

    public Integer getBaseViewRange() {
        return baseViewRange;
    }

    public void setBaseViewRange(Integer baseViewRange) {
        this.baseViewRange = baseViewRange;
    }

    public Integer getBaseSpeed() {
        return baseSpeed;
    }

    public void setBaseSpeed(Integer baseSpeed) {
        this.baseSpeed = baseSpeed;
    }

    public NationEntity getNation() {
        return nation;
    }

    public void setNation(NationEntity nation) {
        this.nation = nation;
    }
}