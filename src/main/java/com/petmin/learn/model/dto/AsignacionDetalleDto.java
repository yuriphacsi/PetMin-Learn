package com.petmin.learn.model.dto;

import java.util.List;

public record AsignacionDetalleDto(AsignacionRefuerzoVistaDto asignacion,
                                   List<PreguntaAsignadaVistaDto> preguntas) {
}
