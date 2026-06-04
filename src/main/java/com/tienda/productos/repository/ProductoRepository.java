package com.tienda.productos.repository;

import com.tienda.productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {


    boolean existsByCodigo(String codigo);


    boolean existsByCodigoAndIdNot(String codigo, Long id);


    Optional<Producto> findByCodigo(String codigo);
}
