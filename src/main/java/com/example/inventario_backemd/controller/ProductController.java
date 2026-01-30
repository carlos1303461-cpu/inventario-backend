package com.example.inventario_backemd.controller;

import com.example.inventario_backemd.dto.ApiResponse;
import com.example.inventario_backemd.model.Product;
import com.example.inventario_backemd.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Endpoints para gestión de productos")
@SecurityRequirement(name = "bearerAuth")
public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService service) {
    this.productService = service;
  }

  @Operation(summary = "Listar todos los productos", description = "Retorna un listado completo de productos registrados en el sistema.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<Product>>> listar() {

    List<Product> productos = productService.findAll();

    ApiResponse<List<Product>> response = ApiResponse.<List<Product>>builder()
        .status(200)
        .message("Lista de productos obtenida correctamente")
        .data(productos)
        .description("Consulta exitosa")
        .build();

    return ResponseEntity.ok(response);
  }

  @Operation(summary = "Obtener un producto por ID", description = "Retorna la información detallada de un producto específico según su identificador único.")
  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Product>> obtener(@PathVariable Long id) {

    Product product = productService.findById(id);

    ApiResponse<Product> response = ApiResponse.<Product>builder()
        .status(200)
        .message("Producto encontrado")
        .data(product)
        .description("Consulta exitosa")
        .build();

    return ResponseEntity.ok(response);
  }

  @Operation(summary = "Crear un producto", description = "Registra un nuevo producto en el sistema y retorna los datos creados.")
  @PostMapping
  public ResponseEntity<ApiResponse<Product>> crear(@Valid @RequestBody Product product) {

    Product creado = productService.create(product);

    ApiResponse<Product> response = ApiResponse.<Product>builder()
        .status(201)
        .message("Producto creado correctamente")
        .data(creado)
        .description("Se insertó un nuevo producto en el sistema")
        .build();

    return ResponseEntity
        .created(URI.create("/api/productos/" + creado.getId()))
        .body(response);
  }

  @Operation(summary = "Actualizar un producto", description = "Modifica los datos de un producto existente según su ID.")
  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Product>> actualizar(
      @PathVariable Long id,
      @Valid @RequestBody Product product) {

    Product actualizado = productService.update(id, product);

    ApiResponse<Product> response = ApiResponse.<Product>builder()
        .status(200)
        .message("Producto actualizado correctamente")
        .data(actualizado)
        .description("Actualización exitosa")
        .build();

    return ResponseEntity.ok(response);
  }

  @Operation(summary = "Eliminar un producto", description = "Elimina un producto del sistema según su ID.")
  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {

    productService.delete(id);

    ApiResponse<Void> response = ApiResponse.<Void>builder()
        .status(204)
        .message("Producto eliminado correctamente")
        .data(null)
        .description("Eliminación exitosa")
        .build();

    return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
  }
}
