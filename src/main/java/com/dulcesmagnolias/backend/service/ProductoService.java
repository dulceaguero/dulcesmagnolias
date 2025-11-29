package com.dulcesmagnolias.backend.service;

import com.dulcesmagnolias.backend.model.Producto;
import com.dulcesmagnolias.backend.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService implements IProductoService {

  private final ProductoRepository productoRepository;

  public ProductoService(ProductoRepository productoRepository) {
    this.productoRepository = productoRepository;
  }

  @Override
  public Producto guardarProducto(Producto producto) {
    return productoRepository.save(producto);
  }

  @Override
  public List<Producto> listarProductos() {
    return productoRepository.findAll();
  }

  @Override
  public Optional<Producto> buscarPorId(Long id) {
    return productoRepository.findById(id);
  }

  @Override
  public Producto buscarPorNombre(String nombre) {
    return productoRepository.findByNombre(nombre);
  }

  @Override
  public void eliminarProducto(Long id) {
    productoRepository.deleteById(id);
  }
}