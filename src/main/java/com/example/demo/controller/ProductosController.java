package com.example.demo.controller;

import com.example.demo.dto.response.ProductosResponse;
import com.example.demo.service.ProductosService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductosController {

    private final ProductosService productosService;

    @PutMapping("/{idProducto}/{nuevoPrecio}")
    public ProductosResponse actualizarPrecio(@PathVariable Long idProducto, @PathVariable BigDecimal nuevoPrecio) {
        return productosService.actualizarPrecio(idProducto, nuevoPrecio);
    }

}
