package com.example.demo.dto.request;


import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;



@Builder
@Value
public class OrdenesRequest {

    @NotNull(message = "El id de la sucursal es obligatorio")
    private Long id;

}
