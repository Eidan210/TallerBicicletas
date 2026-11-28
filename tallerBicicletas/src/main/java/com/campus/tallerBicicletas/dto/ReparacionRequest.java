package com.campus.tallerBicicletas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ReparacionRequest(
        @NotBlank
        @Size(max = 254)
        String descripcion,

        @Positive
        @NotNull
        BigDecimal costo

) {
}
