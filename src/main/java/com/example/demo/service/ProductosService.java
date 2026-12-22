package com.example.demo.service;

import com.example.demo.dto.response.ProductosResponse;
import com.example.demo.entity.Productos;
import com.example.demo.mapper.ProductosMapper;
import com.example.demo.repository.ProductosRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductosService {

    private final ProductosRepository productosRepository;

    private final ProductosMapper productosMapper;

    //PUT
    public ProductosResponse actualizarPrecio(Long idProducto, BigDecimal nuevoPrecio) {
        log.info("Actualizando el precio del producto con ID: " + idProducto);
        Productos productos = productosRepository.findById(idProducto).orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + idProducto));

        productos.setPrecio(nuevoPrecio);
        productosRepository.save(productos);
        log.info("Precio actualizado a: " + nuevoPrecio);

        return productosMapper.toResponse(productos);

    }

}
