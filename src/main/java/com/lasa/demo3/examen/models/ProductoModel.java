package com.lasa.demo3.examen.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ProductoModel {

    private Long producto_id;
    private OrdenModel orden;
    private String codigo;
    private String descripcion;
    private BigDecimal precio;
}
