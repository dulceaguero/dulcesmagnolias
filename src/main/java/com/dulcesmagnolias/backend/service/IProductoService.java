package com.dulcesmagnolias.backend.service;

import com.dulcesmagnolias.backend.model.Producto;

import java.util.List;
import java.util.Optional;

public interface IProductoService {

  Producto guardarProducto(Producto producto);

  List<Producto> listarProductos();

  Optional<Producto> buscarPorId(Long id);

  Producto buscarPorNombre(String nombre);

  void eliminarProducto(Long id);
}