package com.tienda.productos.dto;

import jakarta.validation.constraints.*;


public class ProductoDTO {

    private Long id;

    @NotBlank(message = "El código no puede estar vacío")
    private String codigo;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
    private Double precio;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0, message = "La cantidad no puede ser negativa")
    private Integer cantidad;

    private Boolean estado;



    public ProductoDTO() {}

    public ProductoDTO(Long id, String codigo, String nombre, String descripcion,
                       Double precio, Integer cantidad, Boolean estado) {
        this.id          = id;
        this.codigo      = codigo;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.precio      = precio;
        this.cantidad    = cantidad;
        this.estado      = estado;
    }



    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public String getCodigo()            { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre()            { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion()                   { return descripcion; }
    public void setDescripcion(String descripcion)   { this.descripcion = descripcion; }

    public Double getPrecio()            { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getCantidad()               { return cantidad; }
    public void setCantidad(Integer cantidad)  { this.cantidad = cantidad; }

    public Boolean getEstado()             { return estado; }
    public void setEstado(Boolean estado)  { this.estado = estado; }
}
