package com.pasteleria.pasteleria.dto;

import lombok.Data;

@Data
public class DetalleRequestDTO {
    private Long productoId;
    private int cantidad;
}