package com.petmin.learn.model.dto;

public record DocenteVistaDto(Long id, String nombres, String apellidos, String correo, long cantidadAulas) {
    public String nombreCompleto() { return nombres + " " + apellidos; }
}
