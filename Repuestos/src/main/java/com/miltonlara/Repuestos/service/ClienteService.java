package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    List<Cliente> listar();
    Optional<Cliente> buscarPorCodigo(Integer codigo_cliente);
    Cliente guardar(Cliente cliente);
    Cliente actualizar(Integer codigo_cliente, Cliente cliente);
    void eliminar(Integer codigo_cliente);
}
