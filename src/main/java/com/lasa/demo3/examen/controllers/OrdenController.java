package com.lasa.demo3.examen.controllers;

import com.lasa.demo3.examen.models.OrdenModel;
import com.lasa.demo3.examen.repositories.IOrdenRepository;
import com.lasa.demo3.examen.repositories.entities.Orden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Optional;

@RestController
@RequestMapping("/truper")
public class OrdenController {

    //Inyectamos servicio ...

    //por ahora inyectare repo...
    @Autowired
    IOrdenRepository ordenRepository;

    @GetMapping("/ordenes/v2/{id}")
    public ResponseEntity<OrdenModel> obtenerOrden(@PathVariable Long id){

        OrdenModel ordenModel =  new OrdenModel();
        ordenModel.setId(1l);
        ordenModel.setTotal(new BigDecimal(100));
        ordenModel.setFecha("07112025:10:10:10");
        return new ResponseEntity<>(ordenModel, HttpStatus.OK);
    }

    @GetMapping("/ordenesrepo/v1/{id}")
    public ResponseEntity<Orden> obtenerOrdenRepository(@PathVariable Long id){

        Optional<Orden> orden = ordenRepository.findById(id);
        if (orden.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(orden.get(), HttpStatus.OK);

    }

    @PostMapping("/ordenesrepo/v1")
    public ResponseEntity<Orden> obtenerOrdenRepository(@RequestBody Orden orden){

        ordenRepository.save(orden);

        return new ResponseEntity<>(HttpStatus.OK);

    }

}
