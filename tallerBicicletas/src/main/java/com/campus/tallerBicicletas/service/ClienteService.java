package com.campus.tallerBicicletas.service;

import com.campus.tallerBicicletas.dto.ClienteRequest;
import com.campus.tallerBicicletas.dto.ClienteResponse;
import com.campus.tallerBicicletas.dto.ReparacionResponse;
import com.campus.tallerBicicletas.entity.Cliente;
import com.campus.tallerBicicletas.entity.Reparacion;
import com.campus.tallerBicicletas.repository.ClienteRepository;
import com.campus.tallerBicicletas.repository.ReparacionesRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Validated
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final ReparacionesRepository reparacionesRepository;


    @Transactional
    public ClienteResponse crear(@NotNull @Valid ClienteRequest request){
        Cliente cliente = new Cliente(request.nombre(), request.email());
        Cliente guardado = clienteRepository.save(cliente);

        return toResponse(guardado);
    }

    public ClienteResponse buscarPorId(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));

        return toResponse(cliente);
    }

    public List<ReparacionResponse> buscarPorReparacionesPendientes(Long id){
        return reparacionesRepository.findByClienteIdAndEntregadaFalse(id)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ClienteResponse> listar(){
         return clienteRepository.findAll()
                 .stream()
                 .map(this::toResponse)
                 .toList();
    }

    @Transactional
    public void eliminar(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));
        clienteRepository.delete(cliente);
    }

    @Transactional
    public ClienteResponse actualizar(Long id, ClienteRequest request){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe cliente por este ID: "+id));
        cliente.actualizar(request.nombre(),request.email());
        return toResponse(cliente);
    }


    private ClienteResponse toResponse(Cliente cliente){
        return new ClienteResponse(cliente.getId(), cliente.getNombre(), cliente.getEmail());
    }

    private ReparacionResponse toResponse(Reparacion reparacion){
        return new ReparacionResponse(
                reparacion.getId(),
                reparacion.getCliente().getNombre(),
                reparacion.getDescripcion(),
                reparacion.getCosto(),
                reparacion.getIngreso(),
                reparacion.isEntregada()
        );
    }
}
