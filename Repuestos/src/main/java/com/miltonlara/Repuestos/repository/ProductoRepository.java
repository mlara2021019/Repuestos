package com.miltonlara.Repuestos.repository;

import com.miltonlara.Repuestos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
