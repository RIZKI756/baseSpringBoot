package com.basespringboot.dto;

public record TankResponse(
    Long id,
    String name,
    Integer tier,
    String type,
    Integer baseHp,
    Integer baseArmor,
    Integer baseViewRange,
    Integer baseSpeed,
    Long nationId,
    String nationName
) {}