package com.GroupFutureSync.FutureSync.service;

import com.GroupFutureSync.FutureSync.entity.Categoria;
import com.GroupFutureSync.FutureSync.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository repository;

    public List<Categoria> listarTodas() { return repository.findAll(); }
    public Categoria guardar(Categoria categoria) { return repository.save(categoria); }
}
