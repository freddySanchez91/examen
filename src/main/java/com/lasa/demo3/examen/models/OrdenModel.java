package com.lasa.demo3.examen.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrdenModel {

    private Long id;
    private SucursalModel sucursal;
    private String fecha;
    private BigDecimal total;
    private List<ProductoModel> productos;

}
