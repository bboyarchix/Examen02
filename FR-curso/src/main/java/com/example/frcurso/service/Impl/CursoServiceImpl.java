package com.example.frcurso.service.Impl;

import com.example.frcurso.entity.curso;
import com.example.frcurso.repository.CursoRepository;
import com.example.frcurso.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;


import java.util.List;

public class CursoServiceImpl implements CursoService {
    @Autowired

    private CursoRepository cursoRepository;
    @Override
    public List<curso> findAll() {
        return cursoRepository.findAll();
    }

    @Override
    public List<curso> findByNombre(String nombre) {
        return cursoRepository.findAll ();
    }

    @Override
    public List<curso> findByDuracion(int duracion) {
        return cursoRepository.findAll ();
    }

    @Override
    public List<curso> findByNombreAndDuracion(String nombre, int duracion) {
        return cursoRepository.findAll ();
    }

    @Override
    public List<curso> findByDuracionAndNombre(int duracion, String nombre) {
        return List.of();
    }
}
