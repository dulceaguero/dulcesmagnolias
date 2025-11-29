package com.dulcesmagnolias.backend.repository;

import com.dulcesmagnolias.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
  Producto findByNombre(String nombre);
}