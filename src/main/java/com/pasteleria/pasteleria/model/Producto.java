package com.pasteleria.pasteleria.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private double precio;

    @OneToMany(mappedBy = "producto")
    @JsonIgnore
    private List<DetallePedido> detalles;
}
