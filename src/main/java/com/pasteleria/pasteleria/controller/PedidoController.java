package com.pasteleria.pasteleria.controller;

import com.pasteleria.pasteleria.dto.PedidoDTO;
import com.pasteleria.pasteleria.dto.PedidoRequestDTO;
import com.pasteleria.pasteleria.dto.DetalleRequestDTO;
import com.pasteleria.pasteleria.mapper.PedidoMapper;
import com.pasteleria.pasteleria.model.*;
import com.pasteleria.pasteleria.repository.*;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                            ClienteRepository clienteRepository,
                            ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<PedidoDTO> listar() {
        return pedidoRepository.findAll()
                .stream()
                .map(PedidoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public PedidoDTO guardar(@RequestBody PedidoRequestDTO request) {

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no existe"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);

        List<DetallePedido> detalles = new ArrayList<>();

        for (DetalleRequestDTO d : request.getDetalles()) {

            Producto producto = productoRepository.findById(d.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no existe"));

            DetallePedido det = new DetallePedido();
            det.setProducto(producto);
            det.setCantidad(d.getCantidad());
            det.setPedido(pedido);

            detalles.add(det);
        }

        pedido.setDetalles(detalles);

        Pedido guardado = pedidoRepository.save(pedido);

        return PedidoMapper.toDTO(guardado);
    }
}

