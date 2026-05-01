package com.pasteleria.pasteleria.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.pasteleria.pasteleria.model.Producto;
import com.pasteleria.pasteleria.repository.ProductoRepository;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository repo;

    public ProductoController(ProductoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Producto guardar(@RequestBody Producto p) {
        return repo.save(p);
    }

    @GetMapping
    public List<Producto> listar() {
        return repo.findAll();
    }
}
