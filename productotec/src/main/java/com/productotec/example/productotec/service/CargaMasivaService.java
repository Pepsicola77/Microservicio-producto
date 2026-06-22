package com.productotec.example.productotec.service;

import com.productotec.example.productotec.model.Producto;
import com.productotec.example.productotec.dto.ProductoDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CargaMasivaService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void procesarCarga(List<ProductoDTO> listaDto) {
        int batchSize = 50;

        for (int i = 0; i < listaDto.size(); i++) {
            ProductoDTO dto = listaDto.get(i);

            Producto producto = new Producto();
            //producto.setId(Integer.valueOf(dto.getId()));
            producto.setNombre(dto.getNombre());
            producto.setMarca(dto.getMarca());
            producto.setPrecio(dto.getPrecio());
            producto.setCantidad(dto.getCantidad());

            entityManager.persist(producto);

            if (i > 0 && i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
    }
}
