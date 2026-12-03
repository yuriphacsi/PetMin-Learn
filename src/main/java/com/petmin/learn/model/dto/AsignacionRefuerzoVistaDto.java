package com.petmin.learn.model.dto;

import com.petmin.learn.model.entity.EstadoAsignacion;
import com.petmin.learn.model.entity.NivelDificultad;
import java.time.Instant;

public record AsignacionRefuerzoVistaDto(Long id, Long estudianteId, String estudiante,
                                         String aula, Long temaId, String tema,
                                         NivelDificultad dificultad, int cantidadPreguntas,
                                         Instant fechaCreacion, EstadoAsignacion estado,
                                         String docenteResponsable) {
}
