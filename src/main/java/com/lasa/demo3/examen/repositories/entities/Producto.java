package com.lasa.demo3.examen.repositories.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="PRODUCTOS")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long producto_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_id", nullable = false)
    private Orden orden;

    private String codigo;
    private String descripcion;
    private BigDecimal precio;

}
