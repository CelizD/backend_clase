package com.GroupFutureSync.FutureSync.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity
@Table(name = "categorias")
@Schema(description = "Categoría del producto dentro del sistema")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "ID autoincremental de la categoría",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Schema(
            description = "Nombre de la categoría",
            example = "Electrónica"
    )
    private String nombre;

    // Una categoría puede tener muchos productos
    // mappedBy indica que la relación se maneja en ProductoEntity
    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    @Schema(description = "Lista de productos que pertenecen a la categoría")
    private List<ProductoEntity> productos;

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<ProductoEntity> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoEntity> productos) {
        this.productos = productos;
    }
}