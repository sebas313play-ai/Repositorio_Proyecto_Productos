package com.tienda.productos.service;

import com.tienda.productos.dto.ProductoDTO;

import java.util.List;


public interface ProductoService {

    List<ProductoDTO> listarTodos();

    ProductoDTO buscarPorId(Long id);

    ProductoDTO crear(ProductoDTO dto);

    ProductoDTO actualizar(Long id, ProductoDTO dto);

    void eliminar(Long id);
}
