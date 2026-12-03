package com.petmin.learn.model.service;

import com.petmin.learn.model.dto.DocenteFormDto;
import com.petmin.learn.model.dto.DocenteVistaDto;
import java.util.List;

public interface DocenteService {
    List<DocenteVistaDto> listarDocentes();
    DocenteFormDto obtenerDocentePorId(Long id);
    DocenteVistaDto crearDocente(DocenteFormDto formulario);
    DocenteVistaDto actualizarDocente(Long id, DocenteFormDto formulario);
}
