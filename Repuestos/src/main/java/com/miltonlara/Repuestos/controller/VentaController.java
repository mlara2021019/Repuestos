package com.miltonlara.Repuestos.controller;

import com.miltonlara.Repuestos.model.Venta;
import com.miltonlara.Repuestos.service.VentaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @GetMapping
    public List<Venta> listar() {
        return ventaService.listar();
    }

    @GetMapping("/{codigo_venta}")
    public Venta buscarPorCodigo(@PathVariable("codigo_venta") Integer codigo_venta) {
        return ventaService.buscarPorCodigo(codigo_venta)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    @PostMapping
    public Venta guardar(@RequestBody Venta venta) {
        return ventaService.guardar(venta);
    }

    @PutMapping("/{codigo_venta}")
    public Venta actualizar(@PathVariable("codigo_venta") Integer codigo_venta, @RequestBody Venta venta) {
        return ventaService.actualizar(codigo_venta, venta);
    }

    @DeleteMapping("/{codigo_venta}")
    public void eliminar(@PathVariable("codigo_venta") Integer codigo_venta) {
        ventaService.eliminar(codigo_venta);
    }
}
