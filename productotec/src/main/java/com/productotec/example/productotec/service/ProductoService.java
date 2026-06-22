package com.productotec.example.productotec.service;

import com.productotec.example.productotec.model.Producto;
import com.productotec.example.productotec.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional

public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }
    public Producto findById(Long id) {
        return productoRepository.findById(id).get();
    }
    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }
    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }
}
