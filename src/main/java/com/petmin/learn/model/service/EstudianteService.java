package com.petmin.learn.model.service;

import com.petmin.learn.model.dto.AsignacionRefuerzoVistaDto;
import com.petmin.learn.model.dto.EstudianteFormDto;
import com.petmin.learn.model.dto.EstudianteVistaDto;
import java.util.List;

public interface EstudianteService {
    List<EstudianteVistaDto> listarEstudiantes(Long aulaId, String busqueda);
    EstudianteFormDto obtenerEstudiantePorId(Long id);
    EstudianteVistaDto crearEstudiante(EstudianteFormDto formulario);
    EstudianteVistaDto actualizarEstudiante(Long id, EstudianteFormDto formulario);
    List<AsignacionRefuerzoVistaDto> obtenerAsignacionesDelEstudiante(Long id);
}
