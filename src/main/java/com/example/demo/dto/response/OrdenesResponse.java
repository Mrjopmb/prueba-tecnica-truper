package com.example.demo.dto.response;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class OrdenesResponse {

    @NotNull(message = "El id de la orden es obligatorio")
    private Long idOrden;

    @NotNull(message = "La fecha de la orden es obligatoria")
    private LocalDateTime fecha;

    @NotNull(message = "El total de la orden es obligatorio")
    @DecimalMin(value = "0.01", message = "El total debe ser mayor a 0")
    @DecimalMax(value = "9999999999.99", message = "El total solo admite 10 enteros y 2 decimales")
    private BigDecimal total;

}
