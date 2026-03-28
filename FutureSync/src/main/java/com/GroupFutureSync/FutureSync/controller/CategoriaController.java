package com.GroupFutureSync.FutureSync.controller;

import com.GroupFutureSync.FutureSync.entity.Categoria;
import com.GroupFutureSync.FutureSync.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    @Autowired
    private CategoriaService service;

    @GetMapping
    public List<Categoria> listar() { return service.listarTodas(); }

    @PostMapping
    public Categoria crear(@RequestBody Categoria categoria) { return service.guardar(categoria); }
}