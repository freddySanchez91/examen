package com.lasa.demo3.examen.services.impl;

import com.lasa.demo3.examen.models.OrdenModel;
import com.lasa.demo3.examen.repositories.IOrdenRepository;
import com.lasa.demo3.examen.services.IServiceOrden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceOrden implements IServiceOrden {

    @Autowired
    IOrdenRepository ordenRepository;

    @Override
    public OrdenModel guardarOrden(OrdenModel ordenModel) {
        //Mapeo de Orden (Entity) -> OrdenModel
        //El mape lo podemos ir implementando por struct mapper y sus interfaces o por modelmapper por medio de su bean de configuracion e inyectarlo por constructor en  el servicio necesario
        return null;
    }

    @Override
    public OrdenModel obtenerOrdenPorId(Long id) {

        return null;
    }
}
