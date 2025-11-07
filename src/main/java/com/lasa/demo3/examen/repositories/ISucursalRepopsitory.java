package com.lasa.demo3.examen.repositories;

import com.lasa.demo3.examen.repositories.entities.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISucursalRepopsitory extends JpaRepository<Sucursal, Long> {
}
