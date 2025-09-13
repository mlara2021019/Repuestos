package com.miltonlara.Repuestos.repository;

import com.miltonlara.Repuestos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
