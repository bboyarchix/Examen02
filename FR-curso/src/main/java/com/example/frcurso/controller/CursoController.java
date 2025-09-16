package com.example.frcurso.controller;

import com.example.frcurso.entity.curso;
import com.example.frcurso.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class CursoController {
    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping
    public List<curso> findAll() {
        return cursoRepository.findAll();

    }
     @GetMapping
    public Optional<curso> findById(@RequestParam int id) {
        return cursoRepository.findById(id);
     }
     @PostMapping
    public curso save(@RequestBody curso curso) {
        return cursoRepository.save(curso);
     }
     @PutMapping
    public curso update(@RequestBody curso curso) {
        return cursoRepository.save(curso);
     }
     @DeleteMapping
    public void deleteById(@RequestParam int id) {
        cursoRepository.deleteById(id);

    }
}
