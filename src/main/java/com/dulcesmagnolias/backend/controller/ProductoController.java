package com.dulcesmagnolias.backend.controller;

import com.dulcesmagnolias.backend.model.Producto;
import com.dulcesmagnolias.backend.service.IProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

  private final IProductoService productoService;

  public ProductoController(IProductoService productoService) {
    this.productoService = productoService;
  }


  @PostMapping
  public ResponseEntity<Producto> crearProducto(@Valid @RequestBody Producto producto) {
    Producto nuevo = productoService.guardarProducto(producto);
    return ResponseEntity
        .created(URI.create("/api/productos/" + nuevo.getId())) // devuelve 201 Created
        .body(nuevo);
  }


  @GetMapping
  public ResponseEntity<List<Producto>> listarProductos() {
    return ResponseEntity.ok(productoService.listarProductos());
  }


  @GetMapping("/{id}")
  public ResponseEntity<Producto> buscarPorId(@PathVariable Long id) {
    Optional<Producto> producto = productoService.buscarPorId(id);
    return producto.map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }


  @GetMapping("/buscar")
  public ResponseEntity<Producto> buscarPorNombre(@RequestParam String nombre) {
    Producto producto = productoService.buscarPorNombre(nombre);
    if (producto != null) {
      return ResponseEntity.ok(producto);
    } else {
      return ResponseEntity.notFound().build();
    }
  }


  @PutMapping("/{id}")
  public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id,
      @Valid @RequestBody Producto producto) {
    Optional<Producto> existente = productoService.buscarPorId(id);
    if (existente.isPresent()) {
      Producto actualizado = existente.get();
      actualizado.setNombre(producto.getNombre());
      actualizado.setPrecio(producto.getPrecio());
      actualizado.setCategoria(producto.getCategoria());
      return ResponseEntity.ok(productoService.guardarProducto(actualizado));
    } else {
      return ResponseEntity.notFound().build();
    }
  }


  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
    Optional<Producto> existente = productoService.buscarPorId(id);
    if (existente.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    productoService.eliminarProducto(id);
    return ResponseEntity.noContent().build();
  }
}