package com.lasa.demo3.examen.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SucursalModel {

    private Long sucursal_id;
    private String nombre;
    private List<OrdenModel> ordenes;
}
