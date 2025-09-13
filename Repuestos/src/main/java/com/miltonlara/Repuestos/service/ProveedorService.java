package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Proveedor;
import java.util.List;
import java.util.Optional;

public interface ProveedorService {
    List<Proveedor> listar();
    Optional<Proveedor> buscarPorCodigo(Integer codigoProveedor);
    Proveedor guardar(Proveedor proveedor);
    Proveedor actualizar(Integer codigoProveedor, Proveedor proveedor);
    void eliminar(Integer codigoProveedor);
}
