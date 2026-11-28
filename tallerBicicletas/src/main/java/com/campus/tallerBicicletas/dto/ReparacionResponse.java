package com.campus.tallerBicicletas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReparacionResponse(
        Long id,
        String nombreCliente,
        String descripcion,
        BigDecimal costo,
        LocalDate timestamp,
        boolean entregada
) {
}
