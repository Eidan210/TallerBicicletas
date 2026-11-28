package com.campus.tallerBicicletas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteRequest(

        @NotBlank
        @Size(max = 150)
        String nombre,

        @Email
        @NotBlank
        String email
) {
}
