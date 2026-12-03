package com.petmin.learn.model.dto;

import com.petmin.learn.model.entity.NivelDificultad;
import java.util.List;

public record PreguntaSeleccionDto(Long id, Long temaId, String enunciado,
                                   NivelDificultad dificultad, List<String> alternativas) {
}
