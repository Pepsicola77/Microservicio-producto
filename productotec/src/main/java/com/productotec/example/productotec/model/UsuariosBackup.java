package com.productotec.example.productotec.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "usuarios_backup")
@Data
public class UsuariosBackup {
    @Id
    private Long id;
    private String password;
    private String role;
    private String username;
}