package com.petmin.learn.model.dto;

public record AulaVistaDto(Long id, String nombre, String seccion, Long docenteId,
                           String docenteResponsable, long cantidadEstudiantes) {
    public String getEtiqueta() { return nombre + " · " + seccion; }
}
