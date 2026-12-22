package com.example.demo.controller;

import com.example.demo.dto.request.ProductosRequest;
import com.example.demo.dto.response.OrdenesResponse;
import com.example.demo.service.OrdenesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
public class OrdenesController {

    private final OrdenesService ordenesService;

    @PostMapping("/{idSucursal}")
    @ResponseStatus(HttpStatus.CREATED)
    public OrdenesResponse crearOrden(@RequestBody @Valid List<ProductosRequest> productos, @PathVariable  Long idSucursal) {
        return ordenesService.crearOrden(productos, idSucursal);
    }

   @GetMapping("/{idOrden}")
    public OrdenesResponse obtenerOrden(@PathVariable Long idOrden) {
        return ordenesService.obtenerOrden(idOrden);
    }
}
