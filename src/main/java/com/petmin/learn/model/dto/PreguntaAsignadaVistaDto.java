package com.petmin.learn.model.dto;

import java.util.List;

public record PreguntaAsignadaVistaDto(int orden, String tema, String enunciado,
                                       List<String> alternativas) {
}
