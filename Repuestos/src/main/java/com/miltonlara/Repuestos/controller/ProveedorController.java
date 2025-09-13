package com.miltonlara.Repuestos.controller;

import com.miltonlara.Repuestos.model.Proveedor;
import com.miltonlara.Repuestos.service.ProveedorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public List<Proveedor> listar() {
        return proveedorService.listar();
    }

    @GetMapping("/{codigo_proveedor}")
    public Proveedor buscarPorCodigo(@PathVariable("codigo_proveedor") Integer codigo_proveedor) {
        return proveedorService.buscarPorCodigo(codigo_proveedor)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
    }

    @PostMapping
    public Proveedor guardar(@RequestBody Proveedor proveedor) {
        return proveedorService.guardar(proveedor);
    }

    @PutMapping("/{codigo_proveedor}")
    public Proveedor actualizar(@PathVariable("codigo_proveedor") Integer codigo_proveedor, @RequestBody Proveedor proveedor) {
        return proveedorService.actualizar(codigo_proveedor, proveedor);
    }

    @DeleteMapping("/{codigo_proveedor}")
    public void eliminar(@PathVariable("codigo_proveedor") Integer codigo_proveedor) {
        proveedorService.eliminar(codigo_proveedor);
    }
}
