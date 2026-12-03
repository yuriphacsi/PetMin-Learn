package com.petmin.learn.model.service;

import com.petmin.learn.model.dto.AsignacionDetalleDto;
import com.petmin.learn.model.dto.AsignacionRefuerzoFormDto;
import com.petmin.learn.model.dto.AsignacionRefuerzoVistaDto;
import com.petmin.learn.model.dto.PreguntaSeleccionDto;
import com.petmin.learn.model.entity.NivelDificultad;
import java.util.List;

public interface AsignacionRefuerzoService {
    AsignacionDetalleDto crearAsignacion(AsignacionRefuerzoFormDto formulario);
    List<AsignacionRefuerzoVistaDto> listarAsignaciones(Long aulaId, Long estudianteId);
    List<AsignacionRefuerzoVistaDto> listarAsignacionesPorEstudiante(Long estudianteId);
    AsignacionDetalleDto obtenerDetalleAsignacion(Long id);
    void validarPreguntasSeleccionadas(AsignacionRefuerzoFormDto formulario);
    List<PreguntaSeleccionDto> listarPreguntasDisponibles(Long temaId, NivelDificultad dificultad);
}
