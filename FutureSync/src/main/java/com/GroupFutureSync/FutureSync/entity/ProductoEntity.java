package com.GroupFutureSync.FutureSync.entity;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

/**
 * Entidad que representa la tabla de productos en la base de datos.
 * Incluye validaciones de Bean Validation y anotaciones de Swagger.
 */
@Entity
@Table(name = "productos")
@Schema(description = "Modelo que representa un producto en el sistema")
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "ID autoincremental del producto",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 100)
    @Schema(description = "Nombre del producto", example = "Teclado Mecánico RGB")
    private String nombre;

    @NotNull(message = "El precio no puede ser nulo")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Schema(description = "Precio unitario", example = "85.50")
    private Double precio;

    @Min(value = 0, message = "La cantidad no puede ser negativa")
    @Schema(description = "Stock disponible", example = "50")
    private Long cantidad;

    @Schema(description = "Marca del fabricante", example = "Logitech")
    private String marca;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    @Schema(description = "Categoría a la que pertenece el producto")
    private Categoria categoria;

    // Constructor vacío (Obligatorio para JPA)
    public ProductoEntity() {}

    // Constructor para facilitar la creación de instancias en el servicio o tests
    public ProductoEntity(String nombre, Double precio, Long cantidad, String marca) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.marca = marca;
    }

    // --- GETTERS Y SETTERS ---

    public Long getId() {
        return id;
    }

    // No solemos poner setter para el ID si es autoincremental,
    // pero JPA lo permite si es necesario.
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}