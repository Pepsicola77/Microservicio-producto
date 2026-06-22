package com.productotec.example.productotec.controller;

import com.productotec.example.productotec.model.Producto;
import com.productotec.example.productotec.model.ProductoBackup;
import com.productotec.example.productotec.model.UsuariosBackup;
import com.productotec.example.productotec.repository.ProductoBackupRepository;
import com.productotec.example.productotec.repository.UsuariosBackupRepository;
import com.productotec.example.productotec.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v2/Producto")
public class ProductoController {

    @Autowired
    private ProductoService productoService;
    @GetMapping
    public ResponseEntity<List<Producto>> listar(){
        List<Producto> productos = productoService.findAll();
        if (productos.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(productos);
    }
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        Producto nuevoProducto = productoService.save(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        producto.setId(id);
        Producto productoActualizado = productoService.save(producto);
        return ResponseEntity.ok(productoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    @Autowired
    private ProductoBackupRepository productoBackupRepository;

    @GetMapping("/backup")
    public ResponseEntity<List<ProductoBackup>> listarBackup() {
        return ResponseEntity.ok(productoBackupRepository.findAll());
    }

}
