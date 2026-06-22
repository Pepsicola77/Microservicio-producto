package com.productotec.example.productotec.dto;


import lombok.Data;

@Data
public class ProductoDTO {
    private String id;
    private String nombre;
    private String marca;
    private Double precio;
    private Integer cantidad;
}
