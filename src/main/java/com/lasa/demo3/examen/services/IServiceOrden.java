package com.lasa.demo3.examen.services;

import com.lasa.demo3.examen.models.OrdenModel;

public interface IServiceOrden {

        OrdenModel guardarOrden(OrdenModel ordenModel);
        OrdenModel obtenerOrdenPorId(Long id);
}
