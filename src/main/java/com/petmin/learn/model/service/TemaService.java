package com.petmin.learn.model.service;

import com.petmin.learn.model.entity.Tema;
import java.util.List;

public interface TemaService {
    List<Tema> listarTemas();
    Tema obtenerTemaPorId(Long id);
}
