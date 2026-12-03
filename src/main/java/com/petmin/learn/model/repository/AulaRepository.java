package com.petmin.learn.model.repository;

import com.petmin.learn.model.entity.Aula;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AulaRepository extends JpaRepository<Aula, Long> {
    @EntityGraph(attributePaths = "docenteResponsable")
    List<Aula> findAllByOrderByNombreAscSeccionAsc();
    long countByDocenteResponsableId(Long docenteId);
    boolean existsByDocenteResponsableIdAndNombreIgnoreCaseAndSeccionIgnoreCase(Long docenteId, String nombre, String seccion);
    boolean existsByDocenteResponsableIdAndNombreIgnoreCaseAndSeccionIgnoreCaseAndIdNot(Long docenteId, String nombre, String seccion, Long id);
}
