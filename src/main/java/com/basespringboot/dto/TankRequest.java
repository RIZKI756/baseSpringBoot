package com.basespringboot.dto;

import jakarta.validation.constraints.*;

public record TankRequest(
    @NotBlank(message = "Le nom du char est obligatoire") String name,
    @NotNull(message = "Le tier est obligatoire") @Min(1) @Max(10) Integer tier,
    @NotBlank(message = "Le type est obligatoire") String type,
    @Positive Integer baseHp,
    @PositiveOrZero Integer baseArmor,
    @Positive Integer baseViewRange,
    @Positive Integer baseSpeed,
    @NotNull(message = "L'identifiant de la nation est obligatoire") Long nationId
) {}