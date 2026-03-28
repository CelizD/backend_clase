package com.GroupFutureSync.FutureSync.controller;


import com.GroupFutureSync.FutureSync.entity.Profesor;
import com.GroupFutureSync.FutureSync.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Profesor")
public class PrincipalController {

    @Autowired
    private ProfessorRepository professorRepository;

    @PostMapping
    public Profesor crearProfesor(@RequestBody Profesor profesor) {
        return professorRepository.save(profesor);
    }
}
