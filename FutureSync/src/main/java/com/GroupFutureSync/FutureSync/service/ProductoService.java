package com.GroupFutureSync.FutureSync.service;

import com.GroupFutureSync.FutureSync.entity.Categoria;
import com.GroupFutureSync.FutureSync.entity.ProductoEntity;
import com.GroupFutureSync.FutureSync.repository.CategoriaRepository;
import com.GroupFutureSync.FutureSync.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    @Autowired
    private CategoriaRepository categoriaRepository;  // 👈 agregar esto

    public List<ProductoEntity> listaTodos(){
        return repository.findAll();
    }

    public ProductoEntity guardar(ProductoEntity producto){
        // 👇 resolver categoría antes de guardar
        if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
            Categoria categoria = categoriaRepository.findById(producto.getCategoria().getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + producto.getCategoria().getId()
                    ));
            producto.setCategoria(categoria);
        }
        return repository.save(producto);
    }

    public ProductoEntity actualizar(Long id, ProductoEntity datosNuevos){
        return repository.findById(id).map(p -> {
            p.setNombre(datosNuevos.getNombre());
            p.setPrecio(datosNuevos.getPrecio());
            // 👇 también resolver categoría al actualizar
            if (datosNuevos.getCategoria() != null && datosNuevos.getCategoria().getId() != null) {
                Categoria categoria = categoriaRepository.findById(datosNuevos.getCategoria().getId())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Categoría no encontrada"
                        ));
                p.setCategoria(categoria);
            }
            return repository.save(p);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el producto"));
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

    public List<ProductoEntity> filtrarProductos(Double precioMax, String nombre) {
        if (precioMax != null && nombre != null) {
            return repository.findByPrecioLessThanEqualAndNombreContainingIgnoreCase(precioMax, nombre);
        }
        if (precioMax != null) {
            return repository.findByPrecioLessThanEqual(precioMax);
        }
        if (nombre != null) {
            return repository.findByNombreContainingIgnoreCase(nombre);
        }
        return repository.findAll();
    }

    public ProductoEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado con id: " + id
                ));
    }
}