package com.GroupFutureSync.FutureSync.repository;


import com.GroupFutureSync.FutureSync.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {
    List<ProductoEntity> findByPrecioLessThanEqual(Double precio);

    List<ProductoEntity> findByPrecioLessThanEqualAndNombreContainingIgnoreCase(Double precioMax, String nombre);

    List<ProductoEntity> findByNombreContainingIgnoreCase(String nombre);
}
