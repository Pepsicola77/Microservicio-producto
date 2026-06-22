package com.productotec.example.productotec.repository;

import com.productotec.example.productotec.model.UsuariosBackup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuariosBackupRepository extends JpaRepository<UsuariosBackup, Long> {
}