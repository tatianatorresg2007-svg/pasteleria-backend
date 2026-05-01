package com.pasteleria.pasteleria.dto;

import lombok.Data;

@Data
public class DetallePedidoDTO {
    private Long id;
    private int cantidad;
    private ProductoDTO producto;
}