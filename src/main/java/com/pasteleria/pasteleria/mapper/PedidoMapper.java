package com.pasteleria.pasteleria.mapper;

import com.pasteleria.pasteleria.dto.*;
import com.pasteleria.pasteleria.model.*;

import java.util.ArrayList;
import java.util.List;

public class PedidoMapper {

    public static PedidoDTO toDTO(Pedido pedido) {

        PedidoDTO dto = new PedidoDTO();
        dto.setId(pedido.getId());
        dto.setFecha(pedido.getFecha());

        // CLIENTE
        ClienteDTO c = new ClienteDTO();
        c.setId(pedido.getCliente().getId());
        c.setNombre(pedido.getCliente().getNombre());
        c.setCorreo(pedido.getCliente().getCorreo());
        dto.setCliente(c);

        // DETALLES
        List<DetallePedidoDTO> lista = new ArrayList<>();

        for (DetallePedido d : pedido.getDetalles()) {

            DetallePedidoDTO det = new DetallePedidoDTO();
            det.setId(d.getId());
            det.setCantidad(d.getCantidad());

            ProductoDTO p = new ProductoDTO();
            p.setId(d.getProducto().getId());
            p.setNombre(d.getProducto().getNombre());
            p.setPrecio(d.getProducto().getPrecio());

            det.setProducto(p);

            lista.add(det);
        }

        dto.setDetalles(lista);

        return dto;
    }
}