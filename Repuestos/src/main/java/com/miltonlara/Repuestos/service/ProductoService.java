package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> buscarPorCodigo(Integer codigo_producto);
    Producto guardar(Producto producto);
    Producto actualizar(Integer codigo_producto, Producto producto);
    void eliminar(Integer codigo_producto);
}
