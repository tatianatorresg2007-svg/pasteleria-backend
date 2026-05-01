package com.pasteleria.pasteleria.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.pasteleria.pasteleria.model.DetallePedido;
import com.pasteleria.pasteleria.repository.DetallePedidoRepository;

@RestController
@RequestMapping("/detalles")
public class DetallePedidoController {

    private final DetallePedidoRepository repo;

    public DetallePedidoController(DetallePedidoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<DetallePedido> listar() {
        return repo.findAll();
    }

    @PostMapping
    public DetallePedido guardar(@RequestBody DetallePedido detalle) {
        return repo.save(detalle);
    }
}
