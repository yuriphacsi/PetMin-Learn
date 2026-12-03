package com.petmin.learn.model.repository;

import com.petmin.learn.model.entity.Docente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
    List<Docente> findAllByOrderByApellidosAscNombresAsc();
    boolean existsByCorreoIgnoreCase(String correo);
    boolean existsByCorreoIgnoreCaseAndIdNot(String correo, Long id);
}
