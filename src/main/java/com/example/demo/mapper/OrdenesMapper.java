package com.example.demo.mapper;

import com.example.demo.dto.request.OrdenesRequest;
import com.example.demo.dto.response.OrdenesResponse;
import com.example.demo.entity.Ordenes;
import org.springframework.stereotype.Component;

@Component
public class OrdenesMapper {

    public OrdenesResponse toResponse(Ordenes ordenes) {
        return OrdenesResponse.builder()
                .idOrden(ordenes.getId())
                .fecha(ordenes.getFecha())
                .total(ordenes.getTotal())
                .build();
    }

}
