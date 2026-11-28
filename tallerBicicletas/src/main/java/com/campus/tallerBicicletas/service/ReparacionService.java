package com.campus.tallerBicicletas.service;

import com.campus.tallerBicicletas.dto.ReparacionResponse;
import com.campus.tallerBicicletas.repository.ClienteRepository;
import com.campus.tallerBicicletas.repository.ReparacionesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.Map;

@Service
@Validated
@Transactional(readOnly = true)
public class ReparacionService {
    private final ClienteRepository clienteRepository;
    private final ReparacionesRepository reparacionesRepository;

    public ReparacionService(ClienteRepository clienteRepository, ReparacionesRepository reparacionesRepository) {
        this.clienteRepository = clienteRepository;
        this.reparacionesRepository = reparacionesRepository;
    }

    /*public ReparacionResponse totalPorCliente(){
        Map<String, BigDecimal> CostoPorCliente;

        clienteRepository.findAll().stream()
                .filter()
    }*/
}
