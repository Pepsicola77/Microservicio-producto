package com.productotec.example.productotec.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "producto_backup")
@Data
public class ProductoBackup {
    @Id
    private Long id;
    private Integer cantidad;
    private String marca;
    private String nombre;
    private Double precio;
}