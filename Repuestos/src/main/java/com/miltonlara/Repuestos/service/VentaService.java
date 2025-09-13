package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Venta;
import java.util.List;
import java.util.Optional;

public interface VentaService {
    List<Venta> listar();
    Optional<Venta> buscarPorCodigo(Integer codigo_venta);
    Venta guardar(Venta venta);
    Venta actualizar(Integer codigo_venta, Venta venta);
    void eliminar(Integer codigo_venta);
}
