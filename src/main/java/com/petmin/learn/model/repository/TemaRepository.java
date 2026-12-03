package com.petmin.learn.model.repository;

import com.petmin.learn.model.entity.Tema;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemaRepository extends JpaRepository<Tema, Long> {
    @org.springframework.data.jpa.repository.EntityGraph(attributePaths="asignatura")
    List<Tema> findAllByOrderByNombreAsc();
}
