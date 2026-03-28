package com.GroupFutureSync.FutureSync.controller;

import com.GroupFutureSync.FutureSync.entity.ProductoEntity;
import com.GroupFutureSync.FutureSync.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Gestión del catálogo de productos y existencias")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @Operation(
            summary = "Obtener todos los productos",
            description = "Retorna la lista completa de productos registrados"
    )
    @GetMapping
    public List<ProductoEntity> lista(){
        return service.listaTodos();
    }

    @Operation(
            summary = "Crear nuevo producto",
            description = "Recibe un JSON y lo persiste en la BD"
    )
    @ApiResponse(responseCode = "201", description = "Producto creado correctamente")
    @PostMapping
    public ProductoEntity crear(@Valid @RequestBody ProductoEntity producto){
        return service.guardar(producto);
    }

    @Operation(
            summary = "Actualizar producto",
            description = "Modifica un producto existente mediante su ID"
    )
    @PutMapping("/{id}")
    public ProductoEntity editar(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody ProductoEntity producto
    ){
        return service.actualizar(id, producto);
    }

    @Operation(summary = "Eliminar producto")
    @DeleteMapping("/{id}")
    public void borrar(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable Long id
    ){
        service.eliminar(id);
    }

    @Operation(
            summary = "Filtrar productos",
            description = "Busca productos por nombre o precio máximo"
    )
    @GetMapping("/busqueda")
    public List<ProductoEntity> buscar(
            @Parameter(description = "Precio máximo a filtrar", example = "100.0")
            @RequestParam(required = false) Double precioMax,

            @Parameter(description = "Palabra clave en el nombre", example = "Monitor")
            @RequestParam(required = false) String nombre
    ) {
        return service.filtrarProductos(precioMax, nombre);
    }

    @Operation(summary = "Obtener producto por ID")
    @GetMapping("/{id}")
    public ProductoEntity obtenerUno(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable Long id
    ) {
        return service.buscarPorId(id);
    }

}