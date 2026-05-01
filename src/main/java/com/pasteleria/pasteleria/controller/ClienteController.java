package com.pasteleria.pasteleria.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.pasteleria.pasteleria.model.Cliente;
import com.pasteleria.pasteleria.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repo;

    public ClienteController(ClienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Cliente> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Cliente guardar(@RequestBody Cliente cliente) {
        return repo.save(cliente);
    }
}
