package com.cafeorigen.cafe_origen_api.dto;

import com.cafeorigen.cafe_origen_api.model.Categoria;
import com.cafeorigen.cafe_origen_api.model.Producto;

public record ProductoRequest(String nombre, String descripcion, int precio, Long categoriaId) {

    public Producto aEntidad(Categoria categoria) {
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setCategoria(categoria);
        return producto;
    }
}