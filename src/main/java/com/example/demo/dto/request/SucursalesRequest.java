package com.example.demo.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

@Builder
@Value
public class SucursalesRequest {

    @NotNull(message = "El codigo del producto es obligatorio")
    private String nombre;

}
