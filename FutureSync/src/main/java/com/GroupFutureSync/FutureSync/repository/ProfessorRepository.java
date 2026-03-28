package com.GroupFutureSync.FutureSync.repository;

import com.GroupFutureSync.FutureSync.entity.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Profesor, Long> {
}
