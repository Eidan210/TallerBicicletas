package com.campus.tallerBicicletas.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "reparaciones")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Reparacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descripcion;

    @Column(precision = 19, scale = 2)
    private BigDecimal costo;

    @Column
    private LocalDate ingreso;

    @Column
    private boolean entregada;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public Reparacion(String descripcion, BigDecimal costo, LocalDate ingreso, boolean entregada, Cliente cliente) {
        this.descripcion = descripcion;
        this.costo = costo;
        this.ingreso = ingreso;
        this.entregada = entregada;
        this.cliente = cliente;
    }

    public void asignarCliente(Cliente cliente){
        if(cliente == null){
            throw new IllegalArgumentException("esa reparacion no tiene cliente o no existe");
        }
        this.cliente = cliente;
    }
}
