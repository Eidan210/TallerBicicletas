package com.campus.tallerBicicletas.service;

import com.campus.tallerBicicletas.dto.ReparacionRequest;
import com.campus.tallerBicicletas.dto.ReparacionResponse;
import com.campus.tallerBicicletas.entity.Cliente;
import com.campus.tallerBicicletas.entity.Reparacion;
import com.campus.tallerBicicletas.repository.ClienteRepository;
import com.campus.tallerBicicletas.repository.ReparacionesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@Validated
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ReparacionService {
    private final ClienteRepository clienteRepository;
    private final ReparacionesRepository reparacionesRepository;

    /*public ReparacionResponse totalPorCliente(){
        Map<String, BigDecimal> CostoPorCliente;

        clienteRepository.findAll().stream()
                .filter()
    }*/

    @Transactional
    public ReparacionResponse registrarReparacion(Long clienteId, ReparacionRequest request){
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro el cliente con este ID: "+ clienteId));

        Reparacion reparacion = new Reparacion(request.descripcion(),request.costo());

        cliente.agregarReparacion(reparacion);

        Reparacion guardado = reparacionesRepository.save(reparacion);
        return toResponse(guardado);
    }

    public List<ReparacionResponse> buscarPorReparacionesPendientes(Long id){
        return reparacionesRepository.findByClienteIdAndEntregadaFalse(id)
                .stream()
                .map(this::toResponse)
                .toList();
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
