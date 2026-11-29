package com.campus.tallerBicicletas.controller;

import com.campus.tallerBicicletas.dto.ClienteRequest;
import com.campus.tallerBicicletas.dto.ClienteResponse;
import com.campus.tallerBicicletas.entity.Cliente;
import com.campus.tallerBicicletas.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponse> crear(
            @Valid @RequestBody ClienteRequest request
            ){
        ClienteResponse creado = clienteService.crear(request);

        return ResponseEntity
                .created(URI.create("/api/clientes/"+creado.id()))
                .body(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> buscar(@PathVariable Long id){
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }
}
