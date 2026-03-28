package com.GroupFutureSync.FutureSync.service;

import com.GroupFutureSync.FutureSync.entity.Estudiante;
import com.GroupFutureSync.FutureSync.repository.EstudianteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component // Importante: Sin esto, Spring ignora la clase
public class DataInitializer implements CommandLineRunner {

    @Autowired // Le pide a Spring que traiga al "Mesero" (Repository)
    private EstudianteRepository estudianteRepository;

    @Override
    public void run(String... args) {
        // 1. Creamos el objeto en la memoria de Java (Transient)
        Estudiante nuevoEstudiante = new Estudiante("DanielC ", "danielC@ejemplo.com");

        // 2. Usamos el repositorio para mandarlo a Docker (o tu BD local)
        estudianteRepository.save(nuevoEstudiante);

        // 3. Confirmación
        System.out.println("----------------------------------------------");
        System.out.println("¡ÉXITO: Estudiante guardado en PostgreSQL!");
        System.out.println("----------------------------------------------");
    }
}
