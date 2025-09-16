package com.example.frcurso.service;

import com.example.frcurso.entity.curso;

import java.util.List;

public interface CursoService {
    List<curso> findAll();
    List<curso> findByNombre(String nombre);
    List<curso> findByDuracion(int duracion);
    List<curso> findByNombreAndDuracion(String nombre, int duracion);
    List<curso> findByDuracionAndNombre(int duracion, String nombre);

}
