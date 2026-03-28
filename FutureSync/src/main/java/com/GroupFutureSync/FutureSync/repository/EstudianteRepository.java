package com.GroupFutureSync.FutureSync.repository;


import com.GroupFutureSync.FutureSync.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring que esta es la puerta a la BD
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    // Al heredar de JpaRepository<Entidad, Tipo_de_ID>,
    // ya tienes métodos como .save() y .findAll() listos para usar.
    // Puedes agregar consultas personalizadas si es necesario.
}
