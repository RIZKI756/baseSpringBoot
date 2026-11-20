package com.basespringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NationRequest(
        @NotBlank @Size(max = 255) String name,
        @Size(max = 255) String flagCode
) {
}
