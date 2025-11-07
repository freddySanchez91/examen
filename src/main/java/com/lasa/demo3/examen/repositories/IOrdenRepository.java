package com.lasa.demo3.examen.repositories;

import com.lasa.demo3.examen.repositories.entities.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IOrdenRepository extends JpaRepository<Orden, Long> {


}
