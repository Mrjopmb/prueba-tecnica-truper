package com.example.demo.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.math.BigDecimal;

@Data
public class ProductosRequest {

    @NotNull(message = "El codigo del producto es obligatorio")
    private String codigo;

    @NotNull(message = "La descripcion del producto es obligatoria")
    private String descripcion;

    @NotNull(message = "El precio del producto es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @DecimalMax(value = "9999999999.99", message = "El precio solo admite 10 enteros y 2 decimales")
    private BigDecimal precio;

}
