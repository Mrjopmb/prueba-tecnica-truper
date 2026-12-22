package com.example.demo.mapper;


import com.example.demo.dto.response.ProductosResponse;
import com.example.demo.entity.Productos;
import org.springframework.stereotype.Component;

@Component
public class ProductosMapper {

    public ProductosResponse toResponse(Productos productos) {
        return ProductosResponse.builder()
                .codigo(productos.getCodigo())
                .descripcion(productos.getDescripcion())
                .precio(productos.getPrecio())
                .build();
    }

}
