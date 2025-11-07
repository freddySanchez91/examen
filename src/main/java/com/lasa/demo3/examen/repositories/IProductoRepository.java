package com.lasa.demo3.examen.repositories;

import com.lasa.demo3.examen.repositories.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Long> {
}
