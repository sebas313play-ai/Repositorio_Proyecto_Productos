package com.tienda.productos.service;

import com.tienda.productos.dto.ProductoDTO;
import com.tienda.productos.exception.CodigoDuplicadoException;
import com.tienda.productos.exception.RecursoNoEncontradoException;
import com.tienda.productos.model.Producto;
import com.tienda.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;


    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDTO buscarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Producto no encontrado con id: " + id));
        return toDTO(producto);
    }


    @Override
    public ProductoDTO crear(ProductoDTO dto) {
        // Validar que el código no exista
        if (productoRepository.existsByCodigo(dto.getCodigo())) {
            throw new CodigoDuplicadoException(dto.getCodigo());
        }

        Producto producto = toEntity(dto);
        Producto guardado = productoRepository.save(producto);
        return toDTO(guardado);
    }


    @Override
    public ProductoDTO actualizar(Long id, ProductoDTO dto) {
        // Verificar que el producto exista
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Producto no encontrado con id: " + id));

        // Validar que el nuevo código no esté siendo usado por otro producto
        if (productoRepository.existsByCodigoAndIdNot(dto.getCodigo(), id)) {
            throw new CodigoDuplicadoException(dto.getCodigo());
        }

        // Aplicar cambios
        existente.setCodigo(dto.getCodigo());
        existente.setNombre(dto.getNombre());
        existente.setDescripcion(dto.getDescripcion());
        existente.setPrecio(dto.getPrecio());
        existente.setCantidad(dto.getCantidad());
        existente.setEstado(dto.getEstado() != null ? dto.getEstado() : existente.getEstado());

        Producto actualizado = productoRepository.save(existente);
        return toDTO(actualizado);
    }


    @Override
    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }



    private ProductoDTO toDTO(Producto producto) {
        return new ProductoDTO(
                producto.getId(),
                producto.getCodigo(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getCantidad(),
                producto.getEstado()
        );
    }

    private Producto toEntity(ProductoDTO dto) {
        return new Producto(
                dto.getCodigo(),
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getCantidad(),
                dto.getEstado() != null ? dto.getEstado() : true
        );
    }
}
