package com.petmin.learn.model.repository;

import com.petmin.learn.model.entity.MarcaInicializacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaInicializacionRepository extends JpaRepository<MarcaInicializacion, String> {
}
