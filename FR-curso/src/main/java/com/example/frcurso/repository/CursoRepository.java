package com.example.frcurso.repository;

import com.example.frcurso.entity.curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<curso,Integer> {
}
