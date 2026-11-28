package com.campus.tallerBicicletas.repository;

import com.campus.tallerBicicletas.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
