package com.campus.tallerBicicletas.controller;

import com.campus.tallerBicicletas.dto.ReparacionRequest;
import com.campus.tallerBicicletas.dto.ReparacionResponse;
import com.campus.tallerBicicletas.service.ReparacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/reparaciones")
@RequiredArgsConstructor
public class ReparacionController {

    private final ReparacionService reparacionService;

    @PostMapping("/{id}/reparaciones")
    public ResponseEntity<ReparacionResponse> registrarReparacion(@PathVariable Long id,@Valid @RequestBody ReparacionRequest request){
        ReparacionResponse creada = reparacionService.registrarReparacion(id,request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }
}
