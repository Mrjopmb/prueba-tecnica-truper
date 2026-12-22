package com.example.demo.service;

import com.example.demo.dto.request.ProductosRequest;
import com.example.demo.dto.response.OrdenesResponse;
import com.example.demo.entity.Ordenes;
import com.example.demo.entity.Productos;
import com.example.demo.entity.Sucursales;
import com.example.demo.mapper.OrdenesMapper;
import com.example.demo.repository.OrdenesRepository;
import com.example.demo.repository.ProductosRepository;
import com.example.demo.repository.SucursalesRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrdenesService {

    //Repository
    private final OrdenesRepository ordenesRepository;
    private final ProductosRepository productosRepository;
    private final SucursalesRepository sucursalesRepository;

    //Mapper
    private final OrdenesMapper ordenesMapper;

    //POST
    @Transactional
    public OrdenesResponse crearOrden(List<ProductosRequest> productos, Long sucursalId) {
        log.info("Creando una nueva orden...");

        Sucursales sucursal = sucursalesRepository.findById(sucursalId).
                orElseGet(() -> {
                    log.error("Sucursal no encontrada con ID: " + sucursalId);
                    Sucursales suc = new Sucursales();

                    Random random = new Random();
                    suc.setNombre("Sucursal " + (random.nextInt(100) + 1));
                    return sucursalesRepository.save(suc);
                });

        BigDecimal total = productos.stream()
                .map(ProductosRequest::getPrecio)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        log.info("Total de la orden: " + total);

        Ordenes orden = new Ordenes();
        orden.setFecha(LocalDate.now().atStartOfDay());
        orden.setTotal(total);
        orden.setSucursal(sucursal);
        ordenesRepository.save(orden);

        for(ProductosRequest productoRequest : productos) {
            log.info("Agregando producto a la orden: " + productoRequest.getDescripcion());
            Productos producto = new Productos();
            producto.setCodigo(productoRequest.getCodigo());
            producto.setPrecio(productoRequest.getPrecio());
            producto.setDescripcion(productoRequest.getDescripcion());
            producto.setOrden(orden);
            productosRepository.save(producto);
        }

        return ordenesMapper.toResponse(orden);
    }


    //GET
    @Transactional(readOnly = true)
    public OrdenesResponse obtenerOrden(Long idOrden) {
        log.info("Obteniendo orden con ID: " + idOrden);
        return ordenesRepository.findById(idOrden)
                .map(ordenesMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + idOrden));
    }

}
