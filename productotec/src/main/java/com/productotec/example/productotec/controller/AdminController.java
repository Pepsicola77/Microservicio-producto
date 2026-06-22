package com.productotec.example.productotec.controller;

import com.productotec.example.productotec.model.UsuariosBackup;
import com.productotec.example.productotec.repository.UsuariosBackupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")

public class AdminController {

    @GetMapping("/test")
    public String admin() {
        return "Acceso solo ADMIN";
    }
    @Autowired
    private UsuariosBackupRepository usuariosBackupRepository;

    @GetMapping("/usuarios/backup")
    public ResponseEntity<List<UsuariosBackup>> listarUsuariosBackup() {
        return ResponseEntity.ok(usuariosBackupRepository.findAll());
    }


}
