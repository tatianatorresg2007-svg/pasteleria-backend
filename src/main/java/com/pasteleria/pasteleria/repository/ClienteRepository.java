package com.pasteleria.pasteleria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pasteleria.pasteleria.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}