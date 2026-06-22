package com.productotec.example.productotec.repository;

import com.productotec.example.productotec.model.ProductoBackup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoBackupRepository extends JpaRepository<ProductoBackup, Long> {
}
