package com.campus.tallerBicicletas.repository;

import com.campus.tallerBicicletas.entity.Reparacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReparacionesRepository extends JpaRepository<Reparacion, Long> {

    List<Reparacion> findByClienteIdAndEntregadaFalse(Long clienteId);
}
